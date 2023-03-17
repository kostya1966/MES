/*  Менеджер принтера  X1JET
 * Port 10200 for <ESC> sequences
– can be changed via interface command.
Port 10300 for I/O-Server (online feedbacks)
– The Port by iDesign will be rise for each further system by 1.
Port 10400 for XML-data transfer – fix
 * 
 */
package forms;
import elements.*;
import java.io.IOException;
import java.io.PrintWriter;
import prg.FF;
import prg.P;
import prg.V;
/**
 *
 * @author admin
 */
public class LINX extends X1JET  {
    public LINX() {
        //super("X1JET", "Менеджер принтера X1JET   "+V.IP, 800, 400); //
       super(); //
       this.setTitle("Менеджер принтера LINX   "+V.IP);
       FILEMEM="LINX.config";
       String[] REST=P.RESTOREMEM(FILEMEM, 4);
       ip_s=V.IP; // КАК СЕРВЕР
       port_s=!FF.EMPTY(REST[1]) ? REST[1] : "5553"; //КАК СЕРВЕР
       ip_p=!FF.EMPTY(REST[2]) ? REST[2] : "192.168.9.250"; //192.168.9.250   ПРИНТЕРА
       port_p=!FF.EMPTY(REST[3]) ? REST[3] : "3003"; //10200  ПРИНТЕРА
        CONN_AUTO=false;
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        super.LOAD_OBJ(); //
    }

  @Override    
  public void OPEN(){
  if (V.CONN_AUTO) { 
    CLICK_ALL("B0");      // СОЕДИНЕНИЕ
  } 
  }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
        super.LOC_ABOUT();
    }
   public int GET_REL(){
     return super.GET_REL();   
   }
   
    @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        super.CLICK_ALL(name);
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
                String outs1=new String(OUT,"windows-1251");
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
        super.DESTROY(); //
    }
    
    public String SENDIMAGE(String CODE) {
     java.io.ByteArrayOutputStream byteout=null;        
     String   STR="";
             byteout = new java.io.ByteArrayOutputStream();             
              try {
                // byteout.write(CR); // обнуляем старое задание
                 //byteout.write(ESC); byteout.write("P1-0-002600060;A5mm;123-ПРОВЕРКА ПЕЧАТИ-456".getBytes("windows-1251")); byteout.write(CR);
                 //byteout.write(("JDU|"+CODE+"|").getBytes("windows-1251")); byteout.write(CR);                 
                 byteout.write(("JDU").getBytes()); 
                 byteout.write((char)124); 
                 byteout.write((CODE).getBytes("windows-1251")); 
                 byteout.write((char)124); 
                 byteout.write(CR);                                  
                 byteout.write("PRN".getBytes()); byteout.write(CR);
                 
        } catch (IOException ex) {
               GETF("KOD").SETVALUE("Ошибка формирования команды "+" "+FF.DATETIMEMS());
               return "";
        }
        return WRITE("",byteout.toByteArray());
    }
    
   
    
    
}


/*

*/