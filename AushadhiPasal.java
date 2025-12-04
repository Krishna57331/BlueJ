
/**
 * This is a simple program for an inventory report for Medicine Shop
 *
 * @author Krishna Gurung 
 * @version 1
 */
public class AushadhiPasal
{
    public static void main(String[] args){
        System.out.print('\u000C');
        
        System.out.println("================================================================================================================================================================================");
        System.out.println("\t\t\t Bajhapatan Aushadhi Pasal"); //Name of the store
        System.out.println("================================================================================================================================================================================\n");
        
        System.out.println("\t\t\t Inventory Report");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Medicine Name(ENG)\t - \t Medicine Name(NP)\t - \t Price Per Tablet\t - \t Quantity\t - \t Category\t\t - \t Prescription"); //Column for medine information
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        
        var Paracetamol_Price=1; //Variable to store the price of each tablet
        var Paracetamol_Stock=216; //Variable to store the quantity of medicine present in the inventory
        System.out.println("1. Paracetamol\t\t - \t पयारासिटामोल\t\t - \t Rs."+Paracetamol_Price+"\t\t\t - \t "+Paracetamol_Stock+"\t\t - \t Antipyretics\t\t - \t Not Required"); //Code to display information of medicine
        
        var Diclofenac_Price=5; //Variable to store the price of each tablet
        var Diclofenac_Stock=127; //Variable to store the quantity of medicine present in the inventory
        System.out.println("2. Diclofenac\t\t - \t डाइक्लोफेनेक\t\t - \t Rs."+Diclofenac_Price+"\t\t\t - \t "+Diclofenac_Stock+"\t\t - \t Analgesic\t\t - \t Not Required"); //Code to display information of medicine
        
        var Loratadine_Price=7; //Variable to store the price of each tablet
        var Loratadine_Stock=163; //Variable to store the quantity of medicine present in the inventory
        System.out.println("3. Loratadine\t\t - \t लोराटाडाइन\t\t - \t Rs."+Loratadine_Price+"\t\t\t - \t "+Loratadine_Stock+"\t\t - \t Antihistamines\t\t - \t Not Required"); //Code to display information of medicine
        
        var Omeprazole_Price=6; //Variable to store the price of each tablet
        var Omeprazole_Stock=59; //Variable to store the quantity of medicine present in the inventory
        System.out.println("4. Omeprazole\t\t - \t ओमेप्राजोल\t\t\t - \t Rs."+Omeprazole_Price+"\t\t\t - \t "+Omeprazole_Stock+"\t\t - \t Anti-ulcer\t\t - \t Not Required"); //Code to display information of medicine
        
        var Amoxicillin_Price=11; //Variable to store the price of each tablet
        var Amoxicillin_Stock=174; //Variable to store the quantity of medicine present in the inventory
        System.out.println("5. Amoxicillin\t\t - \t एमोक्सिसिलिन\t\t - \t Rs."+Amoxicillin_Price+"\t\t\t - \t "+Amoxicillin_Stock+"\t\t - \t Antibiotics\t\t - \t Required"); //Code to display information of medicine
        
        var Losartan_Price=8; //Variable to store the price of each tablet
        var Losartan_Stock=182; //Variable to store the quantity of medicine present in the inventory
        System.out.println("6. Losartan\t\t - \t लोसार्टन\t\t\t - \t Rs."+Losartan_Price+"\t\t\t - \t "+Losartan_Stock+"\t\t - \t Antihypertensives\t - \t Required"); //Code to display information of medicine
        
        var Atenolol_Price=3; //Variable to store the price of each tablet
        var Atenolol_Stock=211; //Variable to store the quantity of medicine present in the inventory
        System.out.println("7. Atenolol\t\t - \t एटेनोलोल\t\t\t - \t Rs."+Atenolol_Price+"\t\t\t - \t "+Atenolol_Stock+"\t\t - \t Antihypertensives\t - \t Required"); //Code to display information of medicine
        
        var Metformin_Price=2; //Variable to store the price of each tablet
        var Metformin_Stock=134; //Variable to store the quantity of medicine present in the inventory
        System.out.println("8. Metformin\t\t - \t मेटफर्मिन\t\t\t - \t Rs."+Metformin_Price+"\t\t\t - \t "+Metformin_Stock+"\t\t - \t Antidiabetics\t\t - \t Required"); //Code to display information of medicine
        
        var Ciprofloxacin_Price=8; //Variable to store the price of each tablet
        var Ciprofloxacin_Stock=268; //Variable to store the quantity of medicine present in the inventory
        System.out.println("9. Ciprofloxacin\t - \t सिप्रोफ्लोक्सासिन\t\t - \t Rs."+Ciprofloxacin_Price+"\t\t\t - \t "+Ciprofloxacin_Stock+"\t\t - \t Antibiotics\t\t - \t Required"); //Code to display information of medicine
        
        var Fluoxetine_Price=15; //Variable to store the price of each tablet
        var Fluoxetine_Stock=319; //Variable to store the quantity of medicine present in the inventory
        System.out.println("10. Fluoxetine\t\t - \t फ्लुओक्सेटिन\t\t - \t Rs."+Fluoxetine_Price+"\t\t\t - \t "+Fluoxetine_Stock+"\t\t - \t Antidepressants\t - \t Required"); //Code to display information of medicine
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
}