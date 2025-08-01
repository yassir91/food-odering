import java.util.Scanner;
class swiggy {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        System.out.println("\t\t\t\t***Hotels in chennai*** ");
        System.out.println("---------------------------------");
        System.out.println("1.BUHARI\n2.BILAL\n3.A2B\n4.AMMA CANTEEN\n5.SS HYDeRABAD");
        System.out.println("\t\t\t\t---choose your Hotel---");
        int hotels = sc.nextInt();
        switch (hotels) {
            case 1 -> {
                System.out.println("\t\t\t*Welcome To BUHARI*");
                Thread.sleep(3000);
                System.out.println("Foods available");
                System.out.println("1.MUTTON BIRIYANI\n2.CHICKEN BIRIYANI\n3.BEEF BIRIYANI\n4.TANDOORI\n5.SHAWARMA");
                int foods_sel = sc.nextInt();
                switch (foods_sel) {
                    case 1 -> {
                        System.out.println("you choose MUTTON BIRIYANI" + "\t\t\trate:250");
                        int food_price = 250;
                        System.out.print("select the quantity:");
                        int quality = sc.nextInt();
                        int bill = food_price * quality;
                        System.out.println("total amount is:" + bill);
                        System.out.println("choose your payment \n1.online payment\n2.COD");
                        int payment = sc.nextInt();
                        switch (payment) {
                            case 1 -> {
                                System.out.println("\t\t\t\t---select your payment method---:\n1.Google pay\n2.Phone pay");
                                int pay_met = sc.nextInt();
                                if (pay_met == 1) {
                                    System.out.println("\t\t\t---google pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println("otp:"+sys_otp);
                                        System.out.print("enter the otp:");
                                        int otp = sc.nextInt();
                                        if (otp == sys_otp) {
                                            System.out.println("verifying....");
                                            Thread.sleep(2000);
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                if (pay_met == 2) {
                                    System.out.println("\t\t\t---phone pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.println("enter the otp");
                                        int otp = sc.nextInt();
                                        if (sys_otp == otp) {
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                break;
                            }
                            case 2 -> {
                                System.out.println("you choose cash on delivery");
                                System.out.println("your order will be deliverd soon....");
                                Thread.sleep(2000);
                                System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                break;
                            }
                        }
                    }
                    case 2 -> {
                        System.out.println("you choose CHICKEN BIRIYANI" + "\t\t\trate:200");
                        int food_price = 200;
                        System.out.print("select the quantity:");
                        int quality = sc.nextInt();
                        int bill = food_price * quality;
                        System.out.println("total amount is:" + bill);
                        System.out.println("\t\t\tchoose your payment \n1.online payment\n2.COD");
                        int payment = sc.nextInt();
                        switch (payment) {
                            case 1 -> {
                                System.out.println("\t\t\t\t---select your payment method---:\n1.Google pay\n2.Phone pay");
                                int pay_met = sc.nextInt();
                                if (pay_met == 1) {
                                    System.out.println("\t\t\t---google pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.print("enter the otp:");
                                        int otp = sc.nextInt();
                                        if (otp == sys_otp) {
                                            System.out.println("verifying....");
                                            Thread.sleep(2000);
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                if (pay_met == 2) {
                                    System.out.println("\t\t\t---phone pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.println("enter the otp");
                                        int otp = sc.nextInt();
                                        if (sys_otp == otp) {
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                break;
                            }
                            case 2 -> {
                                System.out.println("you choose cash on delivery");
                                System.out.println("your order will be deliverd soon....");
                                Thread.sleep(2000);
                                System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                break;
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println("you choose BEEF BIRIYANI" + "\t\t\trate:280");
                        int food_price = 280;
                        System.out.print("select the quantity:");
                        int quality = sc.nextInt();
                        int bill = food_price * quality;
                        System.out.println("total amount is:" + bill);
                        System.out.println("choose your payment \n1.online payment\n2.COD");
                        int payment = sc.nextInt();
                        switch (payment) {
                            case 1 -> {
                                System.out.println("\t\t\t\t---select your payment method---:\n1.Google pay\n2.Phone pay");
                                int pay_met = sc.nextInt();
                                if (pay_met == 1) {
                                    System.out.println("\t\t\t---google pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.print("enter the otp:");
                                        int otp = sc.nextInt();
                                        if (otp == sys_otp) {
                                            System.out.println("verifying....");
                                            Thread.sleep(2000);
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                if (pay_met == 2) {
                                    System.out.println("\t\t\t---phone pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.println("enter the otp");
                                        int otp = sc.nextInt();
                                        if (sys_otp == otp) {
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                break;
                            }
                            case 2 -> {
                                System.out.println("you choose cash on delivery");
                                System.out.println("your order will be deliverd soon....");
                                Thread.sleep(2000);
                                System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                break;
                            }
                        }
                    }
                    case 4 -> {
                        System.out.println("you choose TANDOORI" + "\t\t\trate:300");
                        int food_price = 300;
                        System.out.print("select the quantity:");
                        int quality = sc.nextInt();
                        int bill = food_price * quality;
                        System.out.println("total amount is:" + bill);
                        System.out.println("choose your payment \n1.online payment\n2.COD");
                        int payment = sc.nextInt();
                        switch (payment) {
                            case 1 -> {
                                System.out.println("\t\t\t\t---select your payment method---:\n1.Google pay\n2.Phone pay");
                                int pay_met = sc.nextInt();
                                if (pay_met == 1) {
                                    System.out.println("\t\t\t---google pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.print("enter the otp:");
                                        int otp = sc.nextInt();
                                        if (otp == sys_otp) {
                                            System.out.println("verifying....");
                                            Thread.sleep(2000);
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                if (pay_met == 2) {
                                    System.out.println("\t\t\t---phone pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.println("enter the otp");
                                        int otp = sc.nextInt();
                                        if (sys_otp == otp) {
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                break;
                            }
                            case 2 -> {
                                System.out.println("you choose cash on delivery");
                                System.out.println("your order will be deliverd soon....");
                                Thread.sleep(2000);
                                System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                break;
                            }
                        }
                    }
                    case 5 -> {
                        System.out.println("you choose SHAWARMA" + "\t\t\trate:100");
                        int food_price = 100;
                        System.out.print("select the quantity:");
                        int quality = sc.nextInt();
                        int bill = food_price * quality;
                        System.out.println("total amount is:" + bill);
                        System.out.println("choose your payment \n1.online payment\n2.COD");
                        int payment = sc.nextInt();
                        switch (payment) {
                            case 1 -> {
                                System.out.println("\t\t\t\t---select your payment method---:\n1.Google pay\n2.Phone pay");
                                int pay_met = sc.nextInt();
                                if (pay_met == 1) {
                                    System.out.println("\t\t\t---google pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println("the otp: "+sys_otp);
                                        System.out.print("enter the otp:");
                                        int otp = sc.nextInt();
                                        if (otp == sys_otp) {
                                            System.out.println("verifying....");
                                            Thread.sleep(2000);
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                if (pay_met == 2) {
                                    System.out.println("\t\t\t---phone pay---");
                                    System.out.print("enter the bill amount:");
                                    int bill_amou = sc.nextInt();
                                    if (bill == bill_amou) {
                                        int sys_otp = (int) (Math.random() * 9999 + 9999);
                                        System.out.println(sys_otp);
                                        System.out.println("enter the otp");
                                        int otp = sc.nextInt();
                                        if (sys_otp == otp) {
                                            System.out.println("verification successful");
                                            System.out.println("your order will be deliverd soon....");
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                        } else {
                                            System.out.println("invalid otp");
                                            System.out.println("please enter the valid otp");
                                        }
                                    } else {
                                        System.out.println("invalid amount");
                                    }
                                }
                                break;
                            }
                            case 2 -> {
                                System.out.println("you choose cash on delivery");
                                System.out.println("your order will be deliverd soon....");
                                Thread.sleep(2000);
                                System.out.println("\t\t\t---THANK YOU FOR CHOOSING BUHARI---");
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
}

