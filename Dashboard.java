
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame 
{

    JButton balanceButton;
    JButton depositButton;	
    JButton withdrawButton;
    JButton statementButton;
    JButton logoutButton;
    JButton changepinButton;

    private double balance=10000.00;

    private  StringBuilder transactions= new StringBuilder();

    



    Dashboard() {

        setTitle("ATM Dashboard");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(15,23,42));
        setVisible(true);

        setLayout(null);

        JLabel title = new JLabel("ATM DASHBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(550, 30, 300, 40);
        title.setForeground(Color.WHITE);
        add(title);
      
     //balance Button   

        balanceButton = new JButton("Check Balance");
        balanceButton.setBounds(300, 130, 270, 70);
        balanceButton.setFont(new Font("Arial", Font.BOLD, 16));
        balanceButton.setForeground(Color.WHITE);
        balanceButton.setBackground(Color.BLUE);
        add(balanceButton);

        balanceButton.addActionListener(e ->{
         JOptionPane.showMessageDialog(this,"Bal INR=" + balance,"Your Current balance",JOptionPane.INFORMATION_MESSAGE);

        }
      );

     // Depsote Button   

        depositButton = new JButton("Deposit Money");
        depositButton.setBounds(800, 130, 270, 70);
        depositButton.setFont(new Font("Arial", Font.BOLD, 16));
        depositButton.setForeground(Color.WHITE);
        depositButton.setBackground(Color.BLUE);
        add(depositButton);
        depositButton.addActionListener(e ->{

         String input=JOptionPane.showInputDialog(this,"Enter Amount to Deposite:");

         if(input==null)
         {
            return ;
         }
         try
         {
            double amount=Double.parseDouble(input);

            if (amount<=0) 
               {
                  JOptionPane.showMessageDialog(this,"Enter valid Amount:");
               
               }
               else
               {
                  balance += amount;
                  transactions.append("Deposited: ").append(amount).append("\n");
                  JOptionPane.showMessageDialog(this,amount,"Deposite Successfully",JOptionPane.INFORMATION_MESSAGE);


               }
         }
         catch(NumberFormatException ex)
         {
            JOptionPane.showMessageDialog(this,"Please Enter valid Amount:");
         }
        });   

        
         

     //Withdrawal Button   

        withdrawButton = new JButton("Withdraw Money");
        withdrawButton.setBounds(800, 290,  270, 70);
        withdrawButton.setFont(new Font("Arial", Font.BOLD, 16));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.setBackground(Color.BLUE);
        add(withdrawButton);

        withdrawButton.addActionListener(e ->{

         String input=JOptionPane.showInputDialog(this,"Enter Amount to withdrawal:");

         if(input==null)
         {
            return ;
         }
         try
         {
            double amount=Double.parseDouble(input);

            if (amount<=0) 
               {
                  JOptionPane.showMessageDialog(this,"Enter valid Amount:");
               
               }
               else
               {
                  balance -=amount;
                  transactions.append("Withdrawal: ").append(amount).append("\n");
                  JOptionPane.showMessageDialog(this,amount,"Withdrawal Successfully",JOptionPane.INFORMATION_MESSAGE);


               }
         }
         catch(NumberFormatException ex)
         {
            JOptionPane.showMessageDialog(this,"Please Enter valid Amount:");
         }
        });   

        

     //Statement Button   

        statementButton = new JButton("Mini Statement");
        statementButton.setBounds(300, 290,  270, 70);
        statementButton.setFont(new Font("Arial", Font.BOLD, 16));
        statementButton.setForeground(Color.WHITE);
        statementButton.setBackground(Color.BLUE);
        add(statementButton);

        statementButton.addActionListener(e ->{

         String history=transactions.length()==0?"No transactions yet":transactions.toString();

         JOptionPane.showMessageDialog(this,"MINISTATEMENT:-\n" + history + "\n Current Balance=" + balance,"Transaction History",JOptionPane.INFORMATION_MESSAGE);




        });

     //logout Button   

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(300,450, 270, 70);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setBackground(Color.BLUE);
        add(logoutButton);

        logoutButton.addActionListener(e ->{

         int choice=JOptionPane.showConfirmDialog(this,"Are you sure  want to logout ","Confirm logout",JOptionPane.YES_NO_OPTION);

         if(choice==JOptionPane.YES_OPTION)
         {
            this.dispose();
            new login();
         }
        });



     // Change Pin Button


        changepinButton = new JButton("Change PIN");
        changepinButton.setBounds(800, 450, 270, 70);
        changepinButton.setFont(new Font("Arial", Font.BOLD, 16));
        changepinButton.setForeground(Color.WHITE);
        changepinButton.setBackground(Color.BLUE);
        add(changepinButton);

        changepinButton.addActionListener(e ->{

         String oldpin=JOptionPane.showInputDialog(this,"Enter Your Current pin");

         if(oldpin==null)
         {
            return ;
         }

         if(!oldpin.equals(login.currentpin))
         {
            JOptionPane.showMessageDialog(this,"Incorrect current PIN","Invalid",JOptionPane.ERROR_MESSAGE);
            return ;
         }

         String newpin=JOptionPane.showInputDialog(this,"Enter Your New 4-digit Pin");

         if(newpin==null)
         {
            return ;
         }

         if(!newpin.matches("\\d{4}"))
         {
            JOptionPane.showMessageDialog(this,"Pin Must Contain Exactly 4 digits","Invalid Pin",JOptionPane.ERROR_MESSAGE);

            return ;
         }

         String confirmpin=JOptionPane.showInputDialog(this,"Confirm Your PIN");
         
         
         if (confirmpin==null) 
            {
               return ;

            
            }

            if(!newpin.equals(confirmpin))
            {
               JOptionPane.showMessageDialog(this,"PINs do not match!","Error",JOptionPane.ERROR_MESSAGE);

               return ;
            }

            login.currentpin=newpin;

            JOptionPane.showMessageDialog(this,"PIN Changed Successfully!","Success",JOptionPane.INFORMATION_MESSAGE);




        });
    }

    public static void main(String[] args) 
    {
        new Dashboard();
    }

}
