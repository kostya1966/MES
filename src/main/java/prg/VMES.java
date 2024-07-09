package prg;

import aplclass.KafkaServer;
import elements.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
//import aplclass.Kafka;
//import com.lacit.aplclass.Kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
//НЕ ИСПОЛЬЗУЕТСЯ НУЖНО Var_Apl
/**
 *
 * @author rkv
 */
public class VMES {
public static  String idConfig ="1"; //ИДЕНТИЦИКАТОР ТЕКУЩЕЙ НАСТРОЙКИ
public static  String DO_FORM =""; //  ВЫЗОВ ФОРМЫ ПРИ ЗАПУСКЕ
public static  String MES_FILE ="Config_MES.mem"; //  ВЫЗОВ ФОРМЫ ПРИ ЗАПУСКЕ
public static Menu_s _MENU;  //Основное меню

    


/**
  * НАСТРОЙКИ  В ФАЙЛ  ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ
  */
 public static void SAVE_FILE_MES(){
          P.SAVETOMEM(MES_FILE,new String[]{idConfig,DO_FORM,FF.STR(V.FONT_MENU)})  ;
 }
      
/**
  * НАСТРОЙКИ  ИЗ ФАЙЛА В ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ
  */
  public static void RESTORE_FILE_MES(){
        if (!FF.FILE(MES_FILE)) {  //НАСТРОЙКА ПЕРЕМЕННЫХ
          SAVE_FILE_MES();
        }
        
           String[]  anew  = P.RESTOREMEM(MES_FILE,3);
           idConfig=anew[0];
           DO_FORM=anew[1];
           if (anew.length>2 )   {        V.FONT_MENU=FF.VAL(anew[2]);}
           
 }

    
/**
  * Прослушивание порта и соединение с клиентом
  */
static public class LOC_SOCKET extends Thread {
   public Map MAPIN_OUT = null; //карта колекция ПОТОКОВ загруженных соединений
   public ServerSocket SS=null    ;
   public  boolean START = false; //ПРИЗНАК ОПРОСА ПОРТА 
   public int PORT = 5552;
   public int timeout = 3000;
   public Textr T;
   public Formr form;
   public IN_OUT obj;
    @Override
    public void run() {
         MAPIN_OUT = new HashMap<>();                     
        try {
            ///////////////
         SS = new ServerSocket(PORT);
        } catch (IOException ex) {
            //Logger.getLogger(SWiFi.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println(ex.toString())            ;
            T.setText("Ошибка запуска сервера "+ex.toString());
            T.setCaretPosition(T.getText().length());
            return ;
        }
       MAPIN_OUT = new HashMap<>();                     
       Socket socket=null;
       System.out.println("Server START "+PORT);
       T.setText("Сервер START "+PORT+"\n");
       T.setCaretPosition(T.getText().length());
          while (START) {
             // Блокируется до возникновения нового соединения:
           try {
               socket = SS.accept(); // ждем соединения
               if (MAPIN_OUT!=null) { // если не отключили сервер                 
                String  IP=FF.SUBSTR(socket.getInetAddress().toString(),2);
                obj=(IN_OUT)MAPIN_OUT.get(IP);
                if (obj!=null) {
                   System.out.println(IP +" удалить "+socket.toString()+obj.toString());
                    obj.RUN="0";
//                    obj.socket.close();
                } 
                obj=new IN_OUT(socket,form,T,timeout); //НОВЫЙ ОБЪЕКТ
                MAPIN_OUT.put(IP, obj) ;  //ОТКРЫТИЕ НОВОГО ПОТОКА С  СОЕДИНЕНИЕМ И ЗАПИСЬ В МАССИВ ПОТОКОВ
                T.setText(T.getText()+"Соединение c "+obj.IP+" всего:"+MAPIN_OUT.size()+" "+FF.DATETIMES()+"\n");
                T.setCaretPosition(T.getText().length());
               }    
           } catch (SocketException ex) { // не дождались
               T.setText("Нет соединения.......");
           } catch (IOException ex) {
               System.out.println(ex.toString());
           }
  
//          SS.close();

       }
            
    
   }

/**
 * Работа с соединением,получение , обработка и отправка данных
 */
 public class IN_OUT extends Thread {
    private Socket socket;
    private BufferedReader in;
    public PrintWriter out;
    private String IP="";    
    private String RUN="1";
    private String ERR="";
    
    public IN_OUT(Socket s,Formr form,Textr T,int timeout) throws IOException {
//       System.out.println("Соединение с "+socket.getInetAddress().toString());
       socket = s;
       IP=FF.SUBSTR(socket.getInetAddress().toString(),2);
       start(); // вызываем run()
    }
    public void run() {
       try {
       in = new BufferedReader(new InputStreamReader(socket.getInputStream()) );  
//       in = new BufferedReader(new InputStreamReader(socket.getInputStream(),"Cp1251") );  
       // Включаем автоматическое выталкивание:
       //out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(),"Cp866")), true);
       out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(),"Cp1251")), true);
       // Если любой из вышеприведенных вызовов приведет к
       // возникновению исключения, то вызывающий отвечает за
       // закрытие сокета. В противном случае, нить
       // закроет его.
         socket.setSoTimeout(timeout);
           
          while (START && RUN=="1" && socket.isConnected() && !socket.isClosed() && !socket.isInputShutdown()) {
             String STRIN="";
             String STROUT="";
             
         try {
                //System.out.println(FF.DATETIMEMS()+" : "+STRIN);          
//////                 STRIN = in.readLine(); //ЖДЕТ timeout ПОТОМ НА catch (SocketTimeoutException e)
             //
               int  kol = socket.getInputStream().available(); // ПРОВЕРЯЕМ ЕСТЬ ЛИ  ЧТО В ПОТОКЕ
               byte[] IN=new byte[0];
                if (kol > 1) { //ЕСЛИ  ЕСТЬ КОЛ-ВО БАЙТ 2 байта контрольной суммы и еще хотя  бы один  байт
                   IN = new byte[kol]; //СОЗДАЕМ МАССИВ НА ЭТО КОЛ-ВО БАЙТ
                    for (int j = 0; j < kol; j++) {  // ЗАМЕНИЛИ   input.read(IN);
                        IN[j] = (byte) socket.getInputStream().read(); // БЕРЕМ ПОБАЙТОВА
                        }
                    }
              STRIN=new String(IN,"UTF-8"); 
              STRIN = URLDecoder.decode(STRIN, "UTF-8");
                 if (FF.EMPTY(STRIN)) { //если пусто
                     continue;
                 }
             T.setText(T.getText()+"("+IP+"  "+FF.DATETIMEMS()+"  размер:"+STRIN.length()+" " +")\n"+STRIN+"\n");             
             T.setCaretPosition(T.getText().length());
             form.EVENT(IP, STRIN, out);
                    }
                  catch (SocketTimeoutException e) {
//                  System.err.println("Время ожидания приема истекло "+e.toString()+" "+socket.toString()+this.toString());
                  }
         
             catch (Exception e) {
             ERR=e.toString();
             T.setText(T.getText()+"("+IP+"  "+FF.DATETIMEMS()+" Ошибка :"+STROUT.length()+" " +")\n"+ERR);    
             T.setCaretPosition(T.getText().length());
//             out.println(STROUT);  //
                   }
             
          } //ЦИКЛ ОПРОСА
               System.out.println(IP + " "+RUN+" "+socket.toString());          
               socket.close();
       }
       catch (IOException e) {
          System.err.println("Окончание соединения "+e.toString());
       }
    }
 }
     
    
}

//import com.lacit.aplclass.Kafka;
 public static KafkaServer GetKafka(final Formr form, String SUB){
           String AL="CONFIG";
           try {
           String SERVER=A.GETVALS(AL+".KAFKA_SERVER") ;
               KafkaServer CLIENT= new KafkaServer(SERVER,SUB,1500,V.MAC) {
                 @Override
                 public void EVENT(ConsumerRecord<String, String> consumer) {
                      System.out.println("Получено: "+consumer.value());
                      form.EVENT(consumer.topic(),consumer.value());                 }
             } ;
            if  (!CLIENT.init() ) 
            {    CLIENT=null;         
                 P.MESSERR("Не удалост инициализировать брокер Kafka. Нет связи.");
                 return null;      
            }
     
          return CLIENT;
           }          
       catch (Exception e) {
           String err="Ошибка вызова брокер Kafka "+e.toString();
          System.err.println(err);
                 P.MESSERR(err);
                 return null;      
       }
          
 }

    /**
     * Удаляет каталоги создаваемый для блокировок например mqtt3
     * @param path
     * @return
     */
    public static boolean deleteDirflock(String path) {
        boolean lck=false;
        try {
            for (File d : new File(path).listFiles()) {
                if (d.isDirectory() && d.getName().length() > 50) {
                    for (File f : d.listFiles()) {
                        if (f.getName().equals(".lck")  && f.delete()) { // удаляем .lck
                            //     System.out.println("Удаленный файл : " + f.getAbsolutePath());
                            lck=true;
                        }
                    }
                    if (lck && d.delete()) {
                        System.out.println("Удаленная папка: " + d.getAbsolutePath());
                    }
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }

    }



}