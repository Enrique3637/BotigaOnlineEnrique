import dao.*;
import model.*;
import java.util.List;
import java.util.Scanner;

// Classe principal amb menu d opcions per gestionar la botiga
public class App {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        ClientDAO clientDAO = new ClientDAO();
        ProducteDAO producteDAO = new ProducteDAO();
        ComandaDAO comandaDAO = new ComandaDAO();
        ConsultesDAO consultesDAO = new ConsultesDAO();

        int op;

        do {
            System.out.println("===== BOTIGA ONLINE =====");
            System.out.println("1. Llistar clients");
            System.out.println("2. Afegir client");
            System.out.println("3. Actualitzar client");
            System.out.println("4. Eliminar client");

            System.out.println("5. Llistar productes");
            System.out.println("6. Afegir producte");
            System.out.println("7. Actualitzar producte");
            System.out.println("8. Eliminar producte");

            System.out.println("9. Crear comanda");
            System.out.println("10. Llistar comandes d un client");

            System.out.println("0. Sortir");
            System.out.print("Opcio: ");

            op = sc.nextInt();
            sc.nextLine(); // netejar salt de linia

            switch (op) {

                // CRUD CLIENTS
        
                case 1:
                    List<Client> clients = clientDAO.llistar();
                    for (Client c : clients) {
                        System.out.println(c.getId() + " - " + c.getNom() + " - " + c.getCorreu());
                    }
                    break;

                case 2:
                    System.out.print("Nom: ");
                    String nom = sc.nextLine();
                    System.out.print("Correu: ");
                    String correu = sc.nextLine();

                    clientDAO.inserir(new Client(nom, correu));
                    break;

                case 3:
                    System.out.print("ID del client a actualitzar: ");
                    int idAct = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nou nom: ");
                    nom = sc.nextLine();
                    System.out.print("Nou correu: ");
                    correu = sc.nextLine();

                    clientDAO.actualitzar(new Client(idAct, nom, correu));
                    break;

                case 4:
                    System.out.print("ID del client a eliminar: ");
                    int idDel = sc.nextInt();
                    clientDAO.eliminar(idDel);
                    break;

                // CRUD PRODUCTES

                case 5:
                    List<Producte> productes = producteDAO.llistar();
                    for (Producte p : productes) {
                        System.out.println(
                            p.getId() + " - " + p.getNom() +
                            " - " + p.getPreu() + " eur" +
                            " - estoc: " + p.getEstoc()
                        );
                    }
                    break;

                case 6:
                    System.out.print("Nom producte: ");
                    nom = sc.nextLine();
                    System.out.print("Preu: ");
                    double preu = sc.nextDouble();
                    System.out.print("Estoc: ");
                    int estoc = sc.nextInt();

                    producteDAO.inserir(new Producte(nom, preu, estoc));
                    break;

                case 7:
                    System.out.print("ID producte a actualitzar: ");
                    int idProd = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nou nom: ");
                    nom = sc.nextLine();
                    System.out.print("Nou preu: ");
                    preu = sc.nextDouble();
                    System.out.print("Nou estoc: ");
                    estoc = sc.nextInt();

                    producteDAO.actualitzar(new Producte(idProd, nom, preu, estoc));
                    break;

                case 8:
                    System.out.print("ID producte a eliminar: ");
                    int idProdDel = sc.nextInt();
                    producteDAO.eliminar(idProdDel);
                    break;

                // CREAR COMANDA

                case 9:
                    System.out.print("ID del client que fa la comanda: ");
                    int idClient = sc.nextInt();

                    Comanda com = new Comanda(idClient);

                    System.out.print("Numero de linies de la comanda: ");
                    int numLinies = sc.nextInt();

                    for (int i = 0; i < numLinies; i++) {
                        System.out.println("Linia " + (i + 1));

                        System.out.print("ID producte: ");
                        int prodId = sc.nextInt();

                        System.out.print("Quantitat: ");
                        int quant = sc.nextInt();

                        System.out.print("Preu unitari: ");
                        double pu = sc.nextDouble();

                        com.addLinia(new LiniaComanda(prodId, quant, pu));
                    }

                    comandaDAO.crearComanda(com);
                    System.out.println("Comanda creada correctament!");
                    break;

                // CONSULTES (JOIN)

                case 10:
                    System.out.print("ID del client: ");
                    int idClientConsult = sc.nextInt();

                    consultesDAO.llistarComandesClient(idClientConsult);
                    break;

                case 0:
                    System.out.println("Sortint...");
                    break;

                default:
                    System.out.println("Opcio no valida");
            }

            System.out.println();

        } while (op != 0);
    }
}
