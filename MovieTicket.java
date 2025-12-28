public class MovieTicket extends Ticket implements MovieTicketInterface {

    public void add3DGlasses() {
        System.out.println("3D Glasses Added");

    }

    @Override
    public void cancelTicket(String cancel) {
        System.out.println("YOU CAN'T CANCEL THE MOVIE TICKETS");
    }
}