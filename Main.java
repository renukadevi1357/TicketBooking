/*
*  create three entity viewer,MovieTicket,ConcertTicket
*In Viewer there must be ticketId,price,showType,seatCount
* In MovieTicket there should be TickeId,price
* UNIQUE:add3DGlasses method only
* ConcertTicket  there should be TickeId,price
* UNIQUE:addBackstagePass method
* BookTicket method is used to (*) the price with seat and this is for both movie and concert ticket
* After these process,im going to set the required information in main
* To reduce dulplication ,used (ticket) for Viewer,Concertticket and Movieticket
* To have security i used interface for all
*
* */




public class Main {
    public static void main(String args[]) {
        ViewerInterface viewer = new Viewer();
        ViewerInterface viewer1 = new Viewer();
        MovieTicketInterface movieticket = new MovieTicket();
        ConcertTicketInterface concertticket = new ConcertTicket();

        //Required Information

            viewer.setTicketId(1234);
            viewer.setShowType("Movie");
            viewer.setSeatCount(10);
            viewer.setDiscount(20);
            movieticket.setPrice(200);



            viewer1.setTicketId(1234);
            viewer1.setShowType("Concert");
            viewer1.setSeatCount(4);
            viewer1.setDiscount(30);
            concertticket.setPrice(500);


        if (viewer.getShowType() .equals("Movie")){
            movieticket.setTicketId(viewer.getTicketId());
            System.out.println("----------VIEWER :MOVIE----------------");
            System.out.println("Ticket Booked");
            System.out.println("Total Price:");
            System.out.println (movieticket.bookTicket(viewer.getSeatCount()));
            System.out.println("Discount Price");
            movieticket.bookTicket(viewer.getDiscount());
            System.out.println(movieticket.getPrice());
            movieticket.add3DGlasses();


        }
        if(viewer1.getShowType() .equals("Concert")){
            concertticket.setTicketId(viewer1.getTicketId());
            System.out.println("----------VIEWER 1:CONCERT----------------");
            System.out.println("Ticket Booked");
            System.out.println("Total Price:");
            System.out.println (concertticket.bookTicket(viewer1.getSeatCount()));
            System.out.println("Discount Price");
            concertticket.bookTicket(viewer1.getDiscount());
            System.out.println(movieticket.getPrice());
            concertticket.addBackStagePass();

        }
        }
    }
