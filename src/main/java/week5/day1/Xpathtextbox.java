package week5.day1;

public class Xpathtextbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*   1) Relative Xpath
		 *        Attribute based
		 *        Text based
		 *        Collection (Index based)
		 *        
		 *    2) Axes Xpath 
		 *         a) Immediate relationship
		 *         
		 *         Parent child relationship 
		 *         Child parent relationship 
		 *         Grant Parent - Grand child relationship 
		 *         Grand Child - Grand Parent relationship 
		 *         
		 *          b)Distance relationship
		 *          
		 *          Elder sibling relationship 
		 *          Young sibling relationship 
		 *          Elder cousin relationship 
		 *          Younger cousin relationship 
		 *         
		 *  
		 *    Attribute based
		 *    syntax: //tagname[@attribute = 'Value']
		 *    
		 *    Text based
		 *    syntax: //tagname[text()='text']
		 *    
		 *    collection based
		 *    syntax: (//tagname[text()='text'])[2]
		 *    
		 *    Parent child relationship 
		 *    
		 *    syntax: //tagname[text()='text']/child tagname
		 *    
		 *    child parent relationship 
		 *    
		 *    syntax: //div[text()='Cierra']/parent::tagname
		 *    
		 *    Grand parent - Grand child relationship 
		 *    Syntax : //div[@class='rt-tr-group']//div[text()='Kierra']
		 *    
		 *    
		 *     Grand child - Grand parent relationship 
		 *    Syntax : //div[text()='Kierra']/ancestor::div[@role='rowgroup']
		 *    
		 * 
		 * 
		 * 
		 */

	}

}
