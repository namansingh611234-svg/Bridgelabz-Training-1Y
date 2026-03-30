class EarthVolume {
public static void main(String[] args){
int radius = 6378;
double volumeOfEarthInCubicKilometers = (4.0/3)*pi*radius*radius*radius;
double volumeOfEarthInCubicmiles = volumeOfEarthInCubicKilometers*0.239913;
System.out.println("The volume of earth in cubic kilometers is" + volumeOfEarthInCubicKilometers + "and cubic mils is" + volumeOfEarthInCubicmiles);
}
}