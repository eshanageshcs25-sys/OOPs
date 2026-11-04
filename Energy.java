abstract class EnergySource{
int sourceID;
String sourceName;
double energyGenerated;
EnergySource(int sourceID, String sourceName,double energyGenerated){
this.sourceID=sourceID;
this.sourceName=sourceName;
this.energyGenerated=energyGenerated;
}
abstract double calculateEfficiency();
void displayDetails() {
System.out.println("Source ID: " + sourceID);
System.out.println("Source Name: " + sourceName);
System.out.println("Energy Generated: " + energyGenerated + " kWh");
}
}
class SolarEnergy extends EnergySource {
SolarEnergy(int id, String name, double energy) {
super(id, name, energy);
}
double calculateEfficiency() {
return (energyGenerated / 5000) * 100;
}
}
class WindEnergy extends EnergySource {
WindEnergy(int id, String name, double energy) {
super(id, name, energy);
}
double calculateEfficiency() {
return (energyGenerated / 8000) * 100;
}
}
public class Energy {
public static void main(String[] args) {
EnergySource source;
source = new SolarEnergy(101, "Solar Panel", 4000);
source.displayDetails();
System.out.println("Efficiency: " + source.calculateEfficiency() + "%");
System.out.println();
source = new WindEnergy(102, "Wind Turbine", 6400);
source.displayDetails();
System.out.println("Efficiency: " + source.calculateEfficiency() + "%");
}
}