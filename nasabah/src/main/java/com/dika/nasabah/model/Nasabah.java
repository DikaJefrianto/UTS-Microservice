package com.dika.nasabah.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Nasabah {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long kdtransaksi;
    private String nasabah;
    private String jumlahpinjaman;
    private String lamapinjaman;
    private double bunga;
    private double angsuranperbulan;
    private double totalpinjaman;

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

   
    public Long getKdtransaksi() {
        return kdtransaksi;
    }

    public void setKdtransaksi(Long kdtransaksi) {
        this.kdtransaksi = kdtransaksi;
    }

   
    public String getNasabah() {
        return nasabah;
    }

    public void setNasabah(String nasabah) {
        this.nasabah = nasabah;
    }

    
    public String getJumlahpinjaman() {
        return jumlahpinjaman;
    }

    public void setJumlahpinjaman(String jumlahpinjaman) {
        this.jumlahpinjaman = jumlahpinjaman;
    }

    
    public String getLamapinjaman() {
        return lamapinjaman;
    }

    public void setLamapinjaman(String lamapinjaman) {
        this.lamapinjaman = lamapinjaman;
    }

    
    public double getBunga() {
        double jumlahPinjaman = Double.parseDouble(this.jumlahpinjaman);
        this.bunga = jumlahPinjaman * 0.10;
        return this.bunga;
    }

    public void setBunga(double bunga) {
        this.bunga = bunga;
    }

    
    public double getAngsuranperbulan() {
        double jumlahPinjaman = Double.parseDouble(this.jumlahpinjaman);
        double bunga = getBunga();
        int lamaPinjaman = Integer.parseInt(this.lamapinjaman);
        this.angsuranperbulan = (jumlahPinjaman + bunga) / lamaPinjaman;
        BigDecimal roundedValue = BigDecimal.valueOf(this.angsuranperbulan).setScale(2, RoundingMode.HALF_UP);
        return roundedValue.doubleValue();
    }

    public void setAngsuranperbulan(double angsuranperbulan) {
        this.angsuranperbulan = angsuranperbulan;
    }


    public double getTotalpinjaman() {
        double jumlahPinjaman = Double.parseDouble(this.jumlahpinjaman);
        this.totalpinjaman = jumlahPinjaman + getBunga();
        return this.totalpinjaman;
    }

    public void setTotalpinjaman(double totalpinjaman) {
        this.totalpinjaman = totalpinjaman;
    }
}