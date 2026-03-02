package MidtermLab1;

public class DataRecord {

    String transactionID;
    String date;
    String customerName;
    String product;
    String sales;

    public DataRecord(String transactionID, String date, String customerName, String product, String sales) {
        this.transactionID = transactionID;
        this.date = date;
        this.customerName = customerName;
        this.product = product;
        this.sales = sales;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public String getDate() {
        return date;
    }

    public String getSales() {
        return sales;
    }

    public boolean hasMissingValues() {
        return transactionID.isEmpty() ||
               date.isEmpty() ||
               customerName.isEmpty() ||
               product.isEmpty() ||
               sales.isEmpty();
    }
}