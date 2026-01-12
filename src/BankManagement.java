import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

    public  class BankManagement {
        String Uname;
        int UPassWord;
        double UserBalance;
        double Money;
        double Values;

        // Registration of the User Page
        public void Registration() {
            //Registration Of User
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter username");
            String UserName = scan.next();
            System.out.println("Enter Password");
            int Password = scan.nextInt();
            System.out.println("Enter Balance");
            double Balance = scan.nextDouble();

            ArrayList obj = new ArrayList();
            obj.add(UserName);
            obj.add(Password);
            obj.add(Balance);

            HashSet UserData = new HashSet();
            UserData.add(obj);
            Iterator i = UserData.iterator();

            while (i.hasNext()) {
                Object o = i.next();

                if (UserData.contains(obj)) {
                    Iterator it = obj.iterator();
                    {
                        while (it.hasNext()) {
                            Object data = it.next();

                            if (data instanceof String) {
                                String Name = (String) data;
                                Uname = Name.toString();
                            } else if (data instanceof Integer) {
                                Integer UserPassWord = (Integer) data;
                                UPassWord = UserPassWord.intValue();

                            } else {
                                Double Amount = (Double) data;
                                UserBalance = Amount.doubleValue();
                            }
                        }
                    }
                } else {
                    System.out.println("Your Data Is Not Found ");
                }
            }

            LoginUser();

        }
        //User Login Page
        public void LoginUser() {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter Your name");
            String Fname = scan.next();
            System.out.println("Enter your PassWord");
            int UserKey = scan.nextInt();
            if (Uname.equals(Fname) && UPassWord == UserKey) {
                System.out.println("Login Successfully");
            } else {
                System.out.println("your Data is not Found");
            }
        }
        // Check Balance of User
        public void CheckBalance() {
            Scanner scan = new Scanner(System.in);
            System.out.println("enter your password");
            int pass = scan.nextInt();
            if (UPassWord == pass) {
                System.out.println("your Remaining Balance: ");
                System.out.println(UserBalance);
            }

        }
        //WithDraw Balance
        public void WithDraw() {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter your Amount which want to Debit");
            Money = scan.nextDouble();
            UserBalance = UserBalance - Money;
            System.out.println(UserBalance);

            // Transaction History of User
        }public void TransactionHistory() {
            System.out.println("Your Last Transaction");
            System.out.println(Money);
            System.out.println(Values);
        }

        //Credit of User
        public void Credit() {
            Scanner Scan = new Scanner(System.in);
            System.out.println("Enter Credit Amount");
            Values = Scan.nextDouble();
            UserBalance = UserBalance + Values;
            System.out.println(UserBalance);
        }

        public static void main(String[] args) {
            BankManagement DB = new BankManagement(); //Object Creation of BankManagement
            DB.Registration();
            Scanner sc = new Scanner(System.in);
            System.out.println("1.Check Bank Balance  2.WithDraw Balance 3. Credit Amount  ");

            int Choice = sc.nextInt();

            //Use to Choose only one operation
            switch (Choice) {
                case 1:
                    DB.CheckBalance();
                    break;
                case 2:
                    DB.WithDraw();
                    break;
                case 3:
                    DB.Credit();
                    break;
            }
            DB.TransactionHistory();
        }
    }

