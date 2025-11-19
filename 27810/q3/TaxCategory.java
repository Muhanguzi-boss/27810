package q3;

import java.time.LocalDate;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, LocalDate createdDate, LocalDate updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        if (rate <= 0) {
            System.out.println("Rate must be greater than 0");
            return;
        }
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            System.out.println("Code must be at least 3 characters");
            return;
        }
        this.code = code;
    }
}