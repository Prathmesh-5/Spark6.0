package ABHYAS.test6;

public class service {

    void findProduct(int productID) throws ProductNotFoundableException{
        if(productID>=100 && productID<=150){
                throw new ProductNotFoundableException("***ye wala nahi hai product i am SORRY !***");
        }
        else{
            System.out.println("thankyou for buying our product");
        }
    }

}
