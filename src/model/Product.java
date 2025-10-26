package model;

import java.math.BigDecimal;

public class Product {


    private String Designation ;
    private BigDecimal qte ;
    private  BigDecimal prix ;
    private  BigDecimal totale ;


    public Product() {
    }


    public Product(String designation, BigDecimal qte, BigDecimal prix) {
        Designation = designation;
        this.qte = qte;
        this.prix = prix;
        this.totale = qte.multiply(prix);
    }

    public String getDesignation() {
        return Designation;
    }

    public void setDesignation(String designation) {
        Designation = designation;
    }

    public BigDecimal getQte() {
        return qte;
    }

    public void setQte(BigDecimal qte) {
        this.qte = qte;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public BigDecimal getTotale() {
        return totale;
    }

    public void setTotale(BigDecimal totale) {
        this.totale = totale;
    }


    @Override
    public String toString() {
      /*  return "Product{" +
                "Designation='" + Designation + '\'' +
                ", qte=" + qte +
                ", prix=" + prix +
                ", totale=" + totale +
                '}';*/

        return Designation + "\s\s\s\s\s\s\s" + qte + "\s\s\s\s" + prix + "\s\s\s\s" + totale  ;
    }
}
