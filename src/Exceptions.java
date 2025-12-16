public class Exceptions {

    class BunkException extends Exception{
        String accountNamber;
        String ownerName;
        double balance;

        public BunkException (String accountNamber,String ownerName,double balance){
            if (balance < 0){
                throw new InvalidAmountException("Не может быть отрицательным");
            }
            this.accountNamber = accountNamber;
            this.ownerName = ownerName;
            this.balance = balance;
        }

        public BunkException(String message) {
        }

        public void deposit(double amount) throws InvalidAmountException{
            if(amount <= 0 ){
                throw new InvalidAmountException("Больше надо");
            }
            balance+= amount;
        }
        public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException{
            if(amount<=0){
                throw new InvalidAmountException("надо большее");
            }
            if (amount > balance) {
                throw new InsufficientFundsException("Недостаточно средств");
            }
            balance -= amount;
        }
        public double getBalance(){
            return balance;
        }
    }
    class InsufficientFundsException extends BunkException{
        public InsufficientFundsException (String message){
            super(message);
        }
    }
    class InvalidAmountException extends RuntimeException{
        public InvalidAmountException(String message){
            super();
        }
    }
    class AccountNotFoundException extends RuntimeException{
        public AccountNotFoundException(String message){
            super(message);
        }
    }
}
