package com.example.modulul9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "dispozitive_audio")
public class DispozitivAudio implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "denumire")
    private String denumire;

    @ColumnInfo(name = "pret")
    private float pret;

    @ColumnInfo(name = "este_bluetooth")
    private boolean esteBluetooth;

    @ColumnInfo(name = "tip_dispozitiv")
    private String tipDispozitiv;

    @ColumnInfo(name = "marca")
    private String marca;

    @ColumnInfo(name = "rating_calitate")
    private float ratingCalitate;

    @ColumnInfo(name = "are_garantie")
    private boolean areGarantie;

    public DispozitivAudio(int id, String denumire, float pret, boolean esteBluetooth, String tipDispozitiv, String marca, float ratingCalitate, boolean areGarantie) {
        this.id = id;
        this.denumire = denumire;
        this.pret = pret;
        this.esteBluetooth = esteBluetooth;
        this.tipDispozitiv = tipDispozitiv;
        this.marca = marca;
        this.ratingCalitate = ratingCalitate;
        this.areGarantie = areGarantie;
    }

    @Ignore
    public DispozitivAudio(String denumire, float pret, boolean esteBluetooth, String tipDispozitiv, String marca, float ratingCalitate, boolean areGarantie) {
        this.denumire = denumire;
        this.pret = pret;
        this.esteBluetooth = esteBluetooth;
        this.tipDispozitiv = tipDispozitiv;
        this.marca = marca;
        this.ratingCalitate = ratingCalitate;
        this.areGarantie = areGarantie;
    }

    protected DispozitivAudio(Parcel in) {
        id = in.readInt();
        denumire = in.readString();
        pret = in.readFloat();
        esteBluetooth = in.readByte() != 0;
        tipDispozitiv = in.readString();
        marca = in.readString();
        ratingCalitate = in.readFloat();
        areGarantie = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(denumire);
        dest.writeFloat(pret);
        dest.writeByte((byte) (esteBluetooth ? 1 : 0));
        dest.writeString(tipDispozitiv);
        dest.writeString(marca);
        dest.writeFloat(ratingCalitate);
        dest.writeByte((byte) (areGarantie ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<DispozitivAudio> CREATOR = new Creator<DispozitivAudio>() {
        @Override
        public DispozitivAudio createFromParcel(Parcel in) {
            return new DispozitivAudio(in);
        }

        @Override
        public DispozitivAudio[] newArray(int size) {
            return new DispozitivAudio[size];
        }
    };

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public float getPret() {
        return pret;
    }

    public void setPret(float pret) {
        this.pret = pret;
    }

    public boolean isEsteBluetooth() {
        return esteBluetooth;
    }

    public boolean isBluetooth() {
        return esteBluetooth;
    }

    public void setEsteBluetooth(boolean esteBluetooth) {
        this.esteBluetooth = esteBluetooth;
    }

    public String getTipDispozitiv() {
        return tipDispozitiv;
    }

    public String getTip() {
        return tipDispozitiv;
    }

    public void setTipDispozitiv(String tipDispozitiv) {
        this.tipDispozitiv = tipDispozitiv;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public float getRatingCalitate() {
        return ratingCalitate;
    }

    public float getRating() {
        return ratingCalitate;
    }

    public void setRatingCalitate(float ratingCalitate) {
        this.ratingCalitate = ratingCalitate;
    }

    public boolean isAreGarantie() {
        return areGarantie;
    }

    public boolean isGarantie() {
        return areGarantie;
    }

    public void setAreGarantie(boolean areGarantie) {
        this.areGarantie = areGarantie;
    }

    @Override
    public String toString() {
        return "Dispozitiv Audio: " + denumire +
                "\nPreț: " + pret + " RON" +
                "\nBluetooth: " + (esteBluetooth ? "Da" : "Nu") +
                "\nTip: " + tipDispozitiv +
                "\nMarcă: " + marca +
                "\nRating calitate: " + ratingCalitate + "/5" +
                "\nGaranție: " + (areGarantie ? "Da" : "Nu");
    }
}