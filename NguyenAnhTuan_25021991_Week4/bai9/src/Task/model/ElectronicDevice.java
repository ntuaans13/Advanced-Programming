package Task.model;

public class ElectronicDevice extends Product {
    private int warrantyMonths;

    public ElectronicDevice(String id, String name, int warrantyMonths) {
        super(id, name);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDetail() {
        return warrantyMonths + " thang bao hanh";
    }
}