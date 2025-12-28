public interface ViewerInterface extends TicketInterface  {
    public String getShowType();
    public void setShowType(String showType);
    public int getSeatCount();
    public void setSeatCount(int seatCount);
    public int getDiscount();
    public void setDiscount(int discount);
}
