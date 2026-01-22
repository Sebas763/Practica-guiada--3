package com.code;

class Protein{
    private String name;
    private String preparation;

    public Protein(){

    }

    public Protein(String name, String preparation){
        this.name = name;
        this.preparation = preparation;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getPreparation(){
        return preparation;
    }

    public void setPreparation(String preparation){
        this.preparation = preparation;
    }    
}
