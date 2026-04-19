package day08Bank;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class bankSystem {

    public static ArrayList<Account> Custom = new ArrayList<>();
    public static ArrayList<Transaction> Bills = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);
    public static SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");

    public static void main(String[] args) {
        while (true) {
            System.out.println("---欢迎使用银行账户系统---");
            System.out.println("请输入您要选择的业务：开户/销户/信息查询/信息修改/交易/交易记录/退出");
            String str = sc.nextLine();
            switch (str) {
                case "开户":
                    openAccount();
                    break;
                case "销户":
                    System.out.println("请输入您的账号:");
                    String id = sc.nextLine();
                    accountClose(id);
                    break;
                case "信息查询":
                    System.out.println("请输入您的账号:");
                    String id1 = sc.nextLine();
                    Find(id1);
                    break;
                case "信息修改":
                    change();
                    break;
                case "交易":
                    trade();
                    break;
                case "交易记录":
                    record();
                    break;
                case "退出":
                    System.out.println("感谢您的使用！");
                    sc.close();
                    return;
                default:
                    System.out.println("该服务不存在，请重新选择");
                    break;
            }
        }
    }

    public static Account findAccount(String id) {
        if (id == null || id.isEmpty()) return null;
        for (Account account : Custom) {
            if (account == null || account.getId() == null) continue;
            if (account.getId().equals(id)) {
                return account;
            }
        }
        return null;
    }
//------------------开户--------------------------------

    public static void openAccount() {
        System.out.println("账号：");
        String id = sc.nextLine();
        if (findAccount(id) != null) {
            System.out.println("开户失败：该账号已存在，请重新输入！");
            return;
        }
        System.out.println("姓名：");
        String name = sc.nextLine();
        System.out.println("身份证：");
        String idNum = sc.nextLine();
        System.out.println("日期：");
        String time = sc.nextLine();
        Account custom = new Account(id, name, idNum, time, 0.0);
        Custom.add(custom);
        System.out.println("开户成功！");
    }
//-------------------------销户--------------------------------

    public static void accountClose(String id) {
        Account account = findAccount(id);
        if (account == null) {
            System.out.println("账号不存在，请重新输入");
        } else {
            if (account.getMoney() != 0) {
                System.out.println("账户内还有余额，无法销户");
            } else {
                Custom.remove(account);
                System.out.println("销户成功");
            }
        }
    }
//-----------------------信息查询--------------------------

    public static void Find(String id) {
        Account account = findAccount(id);
        if (account == null) {
            System.out.println("账号不存在，请重新输入");
        } else {
            System.out.println("===== 您的账户信息 =====");
            System.out.println("账号：" + account.getId());
            System.out.println("姓名：" + account.getName());
            System.out.println("身份证：" + account.getIdNum());
            System.out.println("开户时间：" + account.getTime());
            System.out.println("预留手机号：" + (account.getPhone().isEmpty() ? "未设置" : account.getPhone()));
            System.out.println("联系地址：" + (account.getAddress().isEmpty() ? "未设置" : account.getAddress()));
            System.out.println("剩余金额：" + account.getMoney() + "元");
        }
    }

    //----------------------信息修改-----------------------------
    public static void change() {
        System.out.println("请输入您的账号：");
        String id = sc.nextLine();
        Account account = findAccount(id);
        if (account == null) {
            System.out.println("账号不存在，请重新输入");
        } else {
            System.out.println("请输入您要修改的信息：预留手机号/联系地址");
            String choice = sc.nextLine();
            switch (choice) {
                case "预留手机号":
                    System.out.print("请输入新的预留手机号：");
                    String newPhone = sc.nextLine();
                    account.setPhone(newPhone);
                    System.out.println("修改成功！");
                    break;
                case "联系地址":
                    System.out.print("请输入新的联系地址：");
                    String newAddress = sc.nextLine();
                    account.setAddress(newAddress);
                    System.out.println("修改成功！");
                    break;
                default:
                    System.out.println("不支持修改该信息（账号、姓名、身份证、余额不可修改）");
                    break;
            }
        }
    }

    //--------------------------------交易---------------------------------------
    public static void trade() {
        System.out.println("请输入您的账号：");
        String id = sc.nextLine();
        Account account = findAccount(id);
        if (account == null) {
            System.out.println("账号不存在，请重新输入");
        } else {
            System.out.println("请输入您的业务：存款/转账/取款");
            String need = sc.nextLine();
            String currentTime= sdf.format(new Date());
            switch (need) {
                case "存款":
                    System.out.println("请输入您要存入的金额：");
                    double money = sc.nextDouble();
                    sc.nextLine();
                    double newMoney = account.getMoney() + money;
                    account.setMoney(newMoney);
                    System.out.println("存入成功，账户余额为：" + account.getMoney());
                    Transaction bill=new Transaction(id,"存款",newMoney,money,null,currentTime);
                    Bills.add(bill);
                    break;
                case "取款":
                    System.out.println("请输入您要取出的金额：");
                    double money1 = sc.nextDouble();
                    sc.nextLine();
                    if (account.getMoney() < money1) {
                        System.out.println("余额不足，账户余额为：" + account.getMoney());
                    } else {
                        double newMoney1 = account.getMoney() - money1;
                        account.setMoney(newMoney1);
                        System.out.println("操作成功，账户余额为：" + account.getMoney());
                        Transaction bill1=new Transaction(id,"取款",newMoney1,money1,null,currentTime);
                        Bills.add(bill1);
                        break;
                    }
                case "转账":
                    System.out.println("请输入您要转账的账户账号：");
                    String id1 = sc.nextLine();
                    Account account1 = findAccount(id1);
                    if (account == null) {
                        System.out.println("账号不存在，请重新输入");
                    } else {
                        System.out.println("请输入您要转出的金额：");
                        double money2 = sc.nextDouble();
                        sc.nextLine();
                        if (account.getMoney() < money2) {
                            System.out.println("余额不足，账户余额为：" + account.getMoney());
                        } else {
                            double newMoney2 = account.getMoney() - money2;
                            account.setMoney(newMoney2);
                            System.out.println("操作成功，账户余额为：" + account.getMoney());
                            Transaction bill1=new Transaction(id,"转账支出",newMoney2,money2,id1,currentTime);
                            Bills.add(bill1);
                            break;
                        }
                    }
            }
        }
    }
//----------------------------------交易记录查询-------------------------------
    public static void record() {
        boolean found = false;
        System.out.println("请输入您要查询的账号：");
        String id = sc.nextLine();
        Account account=findAccount(id);
        if(account==null){
            System.out.println("该账号不存在，请重新输入");
            return;
        }
        else{
            System.out.println("===== 账号 " + id + " 的交易记录 =====");
            System.out.println("流水号\t\t\t交易时间\t\t\t交易类型\t金额\t\t余额\t\t对方账号");
            for(Transaction bill:Bills){
                if(id.equals(bill.getId())){
                    found=true;
                    System.out.println(
                            bill.getId() + "\t" +
                            bill.getTime()+"\t"+
                            bill.getType() + "\t\t" +
                            bill.getAmount() + "\t" +
                            bill.getBalance() + "\t" +
                            (bill.getOtherAccount()== null ? "-" : bill.getOtherAccount()));
                }
                }
            if (!found) {
                System.out.println("该账号暂无交易记录");
            }
        }
    }
}
