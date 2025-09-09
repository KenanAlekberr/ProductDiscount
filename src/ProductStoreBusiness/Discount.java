package ProductStoreBusiness;

public class Discount {
    private String code;
    private double percentage;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        if (percentage >= 0 && percentage <= 100)
            this.percentage = percentage;
        else System.out.println("Discount must be between 0 and 100% !!!");
    }

    @Override
    public String toString() {
        return "Discount{" + "code='" + code + '\'' + ", percentage=" + percentage + '}';
    }
}