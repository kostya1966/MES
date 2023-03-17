/*  Менеджер принтера  X1JET
 * Port 10200 for <ESC> sequences
– can be changed via interface command.
Port 10300 for I/O-Server (online feedbacks)
– The Port by iDesign will be rise for each further system by 1.
Port 10400 for XML-data transfer – fix
 * 
 */
package forms;
import prg.VMES;
import elements.*;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import prg.FF;
import prg.P;
import prg.V;
import prg.VMES.LOC_SOCKET;
/**
 *
 * @author admin
 */
public class X1JET extends Formr  {
    public String FILEMEM="X1JET.config";
    String[] REST=P.RESTOREMEM(FILEMEM, 4);
//    public String ip_s=!FF.EMPTY(REST[0]) ? REST[0] : V.IP; // КАК СЕРВЕР
    public String ip_s=V.IP; // КАК СЕРВЕР
    public String port_s=!FF.EMPTY(REST[1]) ? REST[1] : "5552"; //КАК СЕРВЕР
    public String ip_p=!FF.EMPTY(REST[2]) ? REST[2] : "192.168.9.250"; //192.168.9.250   ПРИНТЕРА
    public String port_p=!FF.EMPTY(REST[3]) ? REST[3] : "10200"; //10200  ПРИНТЕРА
    public int rel_p=0;
    public Socket soc =null;
    public LOC_SOCKET POTOK=null;
    public ServerSocket SS=null    ;
    public LOC_SOCKET.IN_OUT obj;
    public Object[][] esc = new Object[][]{{"<SOH>","<STX>","<ETX>","<EOT>","<ACK>","<TAB>","<CR>","<NAK>","<ESC>"} //СПИСОК УПРАВЛЯЮЩИХ СИМВОЛОВ
                                     ,{0X01,  0X02,   0X03,    0X04,   0X06,   0X09   ,0X0D  ,0X15   ,0X27,}
                                      ,{1       ,2     ,3       ,4      ,6      ,9      ,13   ,21     ,27}};
    public int SOH=1; int STX=2; int ETX=3; int EOT=4;  int ACK=6;   int TAB=9;   int CR=13;   int NAK=21;   int ESC=27; 
    public boolean CONN_AUTO;
    public X1JET() {
        super("X1JET", "Менеджер принтера X1JET   "+V.IP, 800, 400); //
         CONN_AUTO=false;
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        
int i=0;
i++;    L[i] = P.addobjL(this, "LPORT_S", "СЕРВЕР    Порт:");
        F[i] = P.addobjF(this, "PORT_S", port_s, 60, 30); 
        F[i].SETINPUTMASK("999999");      //маска ввода ;
i++;    L[i] = P.addobjL(this, "LIP_S", "IP:");
        F[i] = P.addobjF(this, "IP_S",ip_s, 120, 30); 
        
i++;    L[i] = P.addobjL(this, "LPORT_P", "ПРИНТЕР Порт:");
        F[i] = P.addobjF(this, "PORT_P", port_p, 60, 30); 
        F[i].SETINPUTMASK("999999");      //маска ввода ;
i++;    L[i] = P.addobjL(this, "LIP_P", "IP:");
        F[i] = P.addobjF(this, "IP_P",ip_p, 120, 30); 
        
i++;    F[i] = P.addobjF(this, "REL_S", "СТОП СЕРВЕР", 220, 30); 
        F[i].SETREADONLY(true);
i++;    F[i] = P.addobjF(this, "REL_P", "НЕТ СОЕДИНЕНИЯ", 220, 30); 
        F[i].SETREADONLY(true);

i++;    F[i] = P.addobjF(this, "VAL", " ", 300, 30); 
        //F[i].SETREADONLY(true);
        
        T[0] = P.addobjT(this, "T0", "", 700, 200);
        T[0].SETREADONLY(true); 
        T[0].setFont(new Font("Arial", 3, 14));
        T[0].setAlignmentY(Component.CENTER_ALIGNMENT);
        T[0].setAutoscrolls(true);
        T[1] = P.addobjT(this, "T1", "", 700, 200);
        T[1].SETREADONLY(true); 
        T[1].setFont(new Font("Arial", 3, 14));
        T[1].setAlignmentY(Component.CENTER_ALIGNMENT);
        T[1].setAutoscrolls(true);
        

        B[0] = P.addobjB(this, "B0", "Запуск", 110, 30, "Запуск сервера для приема информации для заданного порта и IP"); B[0].setBackground(Color.GREEN);
        B[1] = P.addobjB(this, "B1", "Соединение", 110, 30, "Соединение с принтером по TCP IP для заданного порта и IP"); B[1].setBackground(Color.GREEN);
        
        B[2] = P.addobjB(this, "B2", "Остановить", 110, 30, "Остановить сервер  принятия сообщений"); B[2].setBackground(Color.red);
        B[3] = P.addobjB(this, "B3", "Разъединить", 110, 30, "Закрытть соединение с пинтером"); B[3].setBackground(Color.red);

        B[4] = P.addobjB(this, "B4", "ТЕСТ", "Отправить тестовое задание на принтер "); 
        B[5] = P.addobjB(this, "B5", "ТЕСТ ОТ СЕРВЕРА", "Отправить тестовое задание на принтер через сервер "); 
        
        //J[0] = P.addobjJ(this, "J0",  700, 200);
        
    }

  @Override    
  public void OPEN(){
  if (CONN_AUTO) { 
    CLICK_ALL("B0");      // СОЕДИНЕНИЕ
  } 
  //CLICK_ALL("B3");        // ТАЙМЕР
  }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
         LOCOBJR=null; LOCOBJD=null; int xy=10;
         locd(GETL("LPORT_S"),0);  locr(GETF("PORT_S"),-xy) ; locr(GETL("LIP_S"),xy);  locr(GETF("IP_S"),-xy) ;    locr(GETF("REL_S"),0) ; locr(GETB("B0"),xy); locr(GETB("B2"),xy);
         locd(GETL("LPORT_P"),xy);  locr(GETF("PORT_P"),-xy) ; locr(GETL("LIP_P"),xy);  locr(GETF("IP_P"),-xy) ;    locr(GETF("REL_P"),0) ; locr(GETB("B1"),xy); locr(GETB("B3"),xy);
         
         locate(GETF("VAL"),null,V.LOC_LEFT,0,T[0].SCROLL,V.LOC_DOWN,0) ;  
         locate(B[4],GETF("VAL"),V.LOC_RIGHT,0,T[0].SCROLL,V.LOC_DOWN,0) ;  
         locate(B[5],B[4],V.LOC_RIGHT,0,T[0].SCROLL,V.LOC_DOWN,0) ;  

        int y=GETL("LPORT_P").Y2+10;
        if (T[0].SCROLL!=null) {            T[0].SCROLL.setBounds(1, y, this.getWidth()/2-20, this.getHeight()-80-y);        }        
        if (T[1].SCROLL!=null) {            T[1].SCROLL.setBounds(T[0].SCROLL.getWidth()+10, y, this.getWidth()/2-20, this.getHeight()-80-y);        }        
 
        
        
    }
   public int GET_REL(){
   rel_p=0;
    try {
       if (soc ==null || !soc.isConnected() || !soc.isBound()) 
       { rel_p=0;  GETF("REL_P").SETVALUE("НЕТ СОЕДИНЕНИЯ");  }
       if (soc !=null &&  soc.isConnected() && soc.isBound()) {
           rel_p=1;        GETF("REL_P").SETVALUE("СОЕДИНЕНИЕ УСТАНОВЛЕНО"); }
     } catch (Exception ex) {  
           System.out.println(ex);         
     }
    return rel_p;   
   }
   
    @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
                    GET_REL();
        if ("B0".equals(name)) { //запуск сервера
             POTOK= new LOC_SOCKET();
             POTOK.START = true;
             POTOK.PORT=FF.VAL(GETF("PORT_S").getText());
             POTOK.T=T[0];
             POTOK.form=THISFORM;
             POTOK.start();
             GETF("REL_S").SETVALUE("СТАРТ СЕРВЕР"); 
        }
        
        if ("B1".equals(name)) { //СОЕДИНЕНИЕ
            if (rel_p==0){
            ip_p=(String)GETF("IP_P").GETVALUE();
            port_p=(String)GETF("PORT_P").GETVALUE();
            
                              InetAddress ipi=null;
            try {
                ipi = InetAddress.getByName(ip_p); // получение из строки ip_p класса адреса 
            } catch (UnknownHostException ex) {
                System.out.println("-1 Ощибка сетевого адреса:"+ex.toString());                                             
                MESS(T[1],"-1 Ощибка сетевого адреса:"+ex.toString());
            }

            try {
                    
                soc = new Socket();
                soc.connect(new InetSocketAddress(ipi, FF.VAL(port_p)), 2000);                
                MESS(T[1],"Соединение "+FF.DATETIMEMS());
            } catch (IOException ex) {
               MESS(T[1],"Ошибка соединения к "+ip_p+" по "+port_p+"  "+ex.getMessage()+" "+FF.DATETIMEMS());
  //             GET_REL();
               return;
            }
           //  String STR="<ESC>*";
           //  String IN=SEND(STR);
            }  else {
                P.MESSERR("Соединение уже установлено");
                return ;
            }   
        }
        
        
        
        if ("B2".equals(name)) { //остановить
             try {
             if (POTOK!=null && POTOK.SS!=null) {
                 POTOK.SS.close();
                 POTOK.SS=null;
                 POTOK.START = false;
                 POTOK.MAPIN_OUT =null;             
                 POTOK=null;
                 System.out.println("Server STOP");
                 MESS(T[0],"Server STOP инициирован пользователем "+FF.DATETIMEMS());            
             }
                 GETF("REL_S").SETVALUE("СТОП СЕРВЕР"); 
             } catch (IOException ex) {
              MESS(T[0],"Ошибка закрытия потока "+ex.getMessage()+" "+FF.DATETIMEMS());            
             }
        }
        if ("B3".equals(name)) { //разединение
            if (rel_p==1){  try {
                //ЕСТЬ СОЕДИНЕНИЕ ЗАКРЫВАЕМ
                soc.close();
                soc=null;
                MESS(T[1],"Соединение разорвано "+FF.DATETIMEMS());
                } catch (IOException ex) {
               MESS(T[1],"Ошибка закрытия соединения "+ex.getMessage()+" "+FF.DATETIMEMS());
                }
            } else {
              //  P.MESSERR("Соединение не было установлено");
                return ;
            }
        }
        if ("B4".equals(name)) { //ЗАПУСТИТЬ ТЕСТ
            if (rel_p==0){
                P.MESSERR("Соединение не  установлено");
                return ;
            }
            String VAL=GETF("VAL").getText();
            if (FF.EMPTY(VAL)){
                P.MESSERR("Введите тестовое значение для задания на печать");
                return ;
            }
             SENDIMAGE(VAL);
        }      
           GET_REL();
           
           
        if ("B5".equals(name)) { //СОЕДИНЕНИЕ С ЛОКАЛЬНЫМ СЕРВЕРОМ
           String ip_pL=(String)GETF("IP_S").GETVALUE();
           String port_pL=(String)GETF("PORT_S").GETVALUE();
            
                              InetAddress ipi=null;
            try {
                ipi = InetAddress.getByName(ip_pL); // получение из строки ip_p класса адреса 
            } catch (UnknownHostException ex) {
                System.out.println("-1 Ощибка сетевого адреса:"+ex.toString());                                             
            }
             Socket    socL=null;
            try {
                    
                socL = new Socket();
                socL.connect(new InetSocketAddress(ipi, FF.VAL(port_pL)), 2000);                
                System.out.println("Соединение "+FF.DATETIMEMS());
            } catch (IOException ex) {
               System.out.println("Ошибка соединения к "+ip_pL+" по "+port_pL+"  "+ex.getMessage()+" "+FF.DATETIMEMS());
  //             GET_REL();
               return;
            }
            String OUT=GETF("VAL").getText()+"\n";
                        try {
                            socL.getOutputStream().write(OUT.getBytes());
                        } catch (IOException ex) {
               System.out.println("Ошибка "+ex.toString()+" "+FF.DATETIMEMS());
                        }
                        try {
                            socL.getOutputStream().flush();
                        } catch (IOException ex) {
               System.out.println("Ошибка "+ex.toString()+" "+FF.DATETIMEMS());
                        }
                        try {
                            socL.close();
                        } catch (IOException ex) {
               System.out.println("Ошибка "+ex.toString()+" "+FF.DATETIMEMS());
                        }
        }
           
    }

    @Override
    public void EVENT(String ip, String text,PrintWriter out) { // выполняется когда сервер получает сообщение
        //obj=(LOC_SOCKET.IN_OUT)POTOK.MAPIN_OUT.get(ip);
        String str="OK";
        if (!str.equals("OK?")) { //ЕСЛИ ЭТО НЕ ПРАВЕРКА СОЕДИНЕНИЯ ЗАСЫЛАЕМ ЗАДАНИЕ НА ПРИНТЕР 
                       GET_REL();
            if (rel_p==0){
                P.MESSERR("Соединение с принтером не  установлено");  // НЕТ СОЕДИНЕНИЯ С ПРИНТЕРОМ
                return ;
            }
                String prn=SENDIMAGE(FF.ALLTRIM13(text)); //ЗАДАНИЕ  В ПРИНТЕР
                if (prn.equals("") ) return;
        }
        out.println(str);  //ОТВЕТ ЯЧЕЙКЕ
        MESS(T[0],"S:"+str+" "+FF.DATETIMEMS());        
        
    }
  
    
public  void MESS (Textr  obj,String mess) {
           obj.SETVALUE(obj.getText()+mess+"\n");
           obj.setCaretPosition(obj.getText().length());
}
/**
 * Транслящия в читаемый вид управляющих символов
 * @param STR
 * @return 
 */
public  String TRANSL(String STR) {
    //int SOH=1; int STX=2; int ETX=3; int EOT=4;  int ACK=6;   int TAB=9;   int CR=13;   int NAK=21;   int ESC=27; 
                STR=STR.replaceAll(String.valueOf((char)SOH),"<SOH>");
                STR=STR.replaceAll(String.valueOf((char)STX),"<STX>");
                STR=STR.replaceAll(String.valueOf((char)ETX),"<ETX>");
                STR=STR.replaceAll(String.valueOf((char)EOT),"<EOT>");
                STR=STR.replaceAll(String.valueOf((char)ACK),"<ACK>");
                STR=STR.replaceAll(String.valueOf((char)TAB),"<TAB>");
                STR=STR.replaceAll(String.valueOf((char)CR),"<CR>\n");
                STR=STR.replaceAll(String.valueOf((char)NAK),"<NAK>");
                STR=STR.replaceAll(String.valueOf((char)ESC),"<ESC>");
    
    return STR;
}


/**
 * Запись массива байт в порт принтера
 * @param CODE - предварительный текст
 * @param OUT  - массив байт
 * @return 
 */
public  String WRITE(String CODE,byte[] OUT) {
byte[] IN; String ins;
               
            try {
               //String outs1=Arrays.toString(OUT);
                String outs1=new String(OUT);
               soc.getOutputStream().write(OUT);
               soc.getOutputStream().flush();
               //T[1].SETVALUE(T[1].getText()+CODE+":"+outs1+"\n");
               MESS(T[1],"S: "+CODE+TRANSL(outs1));
               P.WAIT(300);
               int kol=soc.getInputStream().available();
               IN = new byte[kol];
               if (kol==0) {
//                   GETF("KOD").SETVALUE("Не получен ответ "+FF.DATETIMESS());
                   MESS(T[1],"Не получен ответ "+FF.DATETIMES()); 
                   return "";
               }
               for (int i=0;i<kol;i++) {
                   IN[i]=(byte)soc.getInputStream().read();
               }
               //String ins2=Arrays.toString(IN); //0 0 0 0 0 ,ЧИСЛО СЛЕДУЮЩИХ, НОМЕР АДРЕСАТА, НОМЕР ФУНКЦИИ, ЧИСЛО СЛЕДУЮЩИХ ,ДАННЫЕ
               ins= new String(IN);
               //T[1].SETVALUE(T[1].getText()+ins+":"+kol+"\n");
               //MESS(T[1],"R: "+TRANSL(ins)+":"+kol);
              MESS(T[1],"R: "+TRANSL(ins));
               
            } catch (IOException ex) {
               //GETF("KOD").SETVALUE("Ошибка создания потока записи\n"+ex.getMessage());
               MESS(T[1],"Ошибка создания потока записи\n"+ex.getMessage());               
               return "";
            }
                           return ins;

}


    @Override
    public void DESTROY() {
       CLICK_ALL("B2"); 
       CLICK_ALL("B3"); 
       
        P.SAVETOMEM(FILEMEM,new String[]{GETF("IP_S").getText(),GETF("PORT_S").getText(),GETF("IP_P").getText(),GETF("PORT_P").getText()});            
        super.DESTROY(); //
    }
    /***
     * Не используется, для примера как набор команд
     * @param CODE
     * @return 
     */
    public String SEND(String CODE) {
    java.io.ByteArrayOutputStream byteout=null;        
    String   STR="";
        if (CODE.equals("<ESC>*")) {   // <ESC>*  Handshake 
             STR="*";
        }    
        if (CODE.equals("<ESC>C<CR>")) {   // <ESC>C<CR>  Delete print memory
             STR="C";
        }    
        if (CODE.equals("<ESC>C0<CR>")) {   // <ESC>C0<CR>  Print pause / stop
             STR="C0";
        }    
        if (CODE.equals("<ESC>C1<CR>")) {   // <ESC>C1<CR>  Continue printing after pause
             STR="C1";
        }    
        if (CODE.equals("<ESC>F<CR>")) {   // <ESC>F Start printing without photocell
             STR="F";
        }    
        if (CODE.equals("<ESC><CR>")) {   //  <ESC>CR Reset ink level
             STR="";
        }    
        if (CODE.equals("<ESC>R<CR>")) {   //   <ESC>R Spit
             STR="R";
        }    

             byteout = new java.io.ByteArrayOutputStream();             
             byteout.write(ESC);
        
        try {
            if (!STR.equals("")) {
                byteout.write(STR.getBytes());
            }
            } catch (IOException ex) {
               MESS(T[1],"Ошибка формирования команды "+STR+ex.getMessage()+" "+FF.DATETIMEMS());
               return "";
            }
            byteout.write(CR);
            //return WRITE(CODE+":",byteout.toByteArray());
            return WRITE("",byteout.toByteArray());
        
    }
    public String SENDIMAGE(String CODE) {
     java.io.ByteArrayOutputStream byteout=null;        
     String   STR="";
             byteout = new java.io.ByteArrayOutputStream();             
              try {
                 byteout.write(ESC);  byteout.write("EW----;rkv.00I".getBytes()); byteout.write(CR);
                 //byteout.write(ESC); byteout.write("P1-0-002600060;A5mm;123-ПРОВЕРКА ПЕЧАТИ-456".getBytes("windows-1251")); byteout.write(CR);
                 byteout.write(ESC); byteout.write(("P1-0-000000000;A5mm;"+CODE).getBytes("windows-1251")); byteout.write(CR);                 
                 byteout.write(ESC); byteout.write("EX----;".getBytes()); byteout.write(CR);
                 byteout.write(STX); byteout.write("TZrkv.00I;11".getBytes()); byteout.write(CR); byteout.write(ETX);
                 
        } catch (IOException ex) {
               GETF("KOD").SETVALUE("Ошибка формирования команды для TZrkv.00I;11"+" "+FF.DATETIMEMS());
               return "";
        }
        return WRITE("",byteout.toByteArray());
    }
    
   
public static byte[] doubleTOByte(double value) {
    byte[] bytes = new byte[8];
    ByteBuffer.wrap(bytes).putDouble(value);
    return bytes;
}

public static double BytetoDouble(byte[] bytes) {
    return ByteBuffer.wrap(bytes).getDouble();
}    

public static int Bytetoint(byte[] bytes) {
    return ByteBuffer.wrap(bytes).getInt();
}    
    
    
    
}


/*
<ESC>EW----;126.00I<CR>
<ESC>P1-0-000000020;8;WEBER<TAB>Testprint<CR>
<ESC>P1-0-006200000;7;EXP:31.12.2008<CR>
<ESC>D1-0-006800288;10;0000000;ij:kl:mn<CR>
<ESC>B70A0600014600000;5;401234567890<CR>
<ESC>EX----;<CR>
read: Ok<CR>

<ESC>EW----;126.00I<CR>
<ESC>P1t0-032200040;arial.ttf:189:0:0:1:0:LO:L;123456ПРОВЕРКА ПЕЧАТИ7890<CR>
<ESC>P1-0-000000000:h=24<CR>
<ESC>EX----;<CR>

<ESC>EW----;126.00I<CR>
<ESC>P1-0-002600060;A5mm;123456ПРОВЕРКА ПЕЧАТИ7890<CR>
<ESC>EX----;<CR>
<STX>TZ126.00I;11<CR><ETX>

<ESC>EW----;126.00I<CR>
<ESC>P1-0-000800000;A8mm;-1-<CR>
<ESC>P1r0-004720000;;<CR>
<ESC>P1-0-000000000:h=24<CR>
<ESC>N----;0200;;;;;10;10;10;;;;;;;;;;;;<CR>
<ESC>EX----;<CR>

<ESC>EW----;126.00I<CR>
<ESC>P1-0-000000000;A4mm;_____________________________________________________________________________________________________________________________________<CR>
<ESC>P1r0-094490000;;<CR>
<ESC>P1-0-000000000:h=24<CR>
<ESC>EX----;<CR>

*/