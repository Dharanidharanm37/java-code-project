package singlinheritance;

class animal {
    		void eat(){
    			System.out.println("can eat");
    			}
    	}

 class dog extends animal{
    		void bark() {
    			System.out.println("can bark");

    		}
    		public static void main(String[] args) {
    			dog d=new dog();
    			d.bark();
    			d.eat();
    		}

	}
