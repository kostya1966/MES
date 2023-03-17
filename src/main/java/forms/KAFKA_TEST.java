/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package forms;
import elements.*;
import aplclass.KafkaServer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import prg.FF;
import prg.P;
import prg.V;

/**
 *
 * @author Hit
 */
public class KAFKA_TEST extends MQTT_TEST {
    public String FILEMEM="KAFKA_TEST.MEM";
    public String[] REST;
  //  public String SERVER=REST[0];
  //  public String TOPIC_PUB=REST[1];
  //  public String TOPIC_SUB=REST[2];
      public KafkaServer CLIENT;
  //  private String b21=" Соединение   ";
  //  private String b22="Разъединение";
      
    public KAFKA_TEST() {
        super();
        this.setName("KAFKA_TEST");
        this.setTitle("Тест протокола обмена KAFKA");
        REST=  P.RESTOREMEM(FILEMEM, 4); 
        SERVER=REST[0];
        TOPIC_PUB=REST[1];
        TOPIC_SUB=REST[2];
         
    }

   @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        super.LOAD_OBJ();
        T[0].SETVALUE(REST[3]);
    }

    @Override
    public void DESTROY() {
   //     CLICK_ALL("B1");  // сохранить
        if (CLIENT!=null) {
         CLIENT.DISCONNNECT();
        }
        super.DESTROY(); //To change body of generated methods, choose Tools | Templates.
    }
    
          @Override
    public void EVENT(String topic,String text) {// вызывается при получении 
        String str=GETT("MSGR").getText()+"\n"+FF.DATETIMES()+"\n"+topic+"\n"+text;
        GETT("MSGR").setText(str);
        GETT("MSGR").setCaretPosition(str.length());
    }

    
    @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        if ("B1".equals(name)) {
        P.SAVETOMEM(FILEMEM,new String[]{GETF("SERVER").getText(),GETF("TOPIC_PUB").getText(),GETF("TOPIC_SUB").getText(),GETT("MSG").getText()});
        }
        
        if ("B2".equals(name)) {
           if (GETB(name).getText().equals(b21)){ //СОЗДАНИЕ ОБЪЕКТА  УСТАНОВКА СОЕДИНЕНИЯ
             CLIENT= new KafkaServer(GETF("SERVER").getText(),GETF("TOPIC_SUB").getText(),1500,V.MAC) {
                 @Override
                 public void EVENT(ConsumerRecord<String, String> consumer) {
                      THISFORM.EVENT(consumer.topic(),consumer.value());                 }
             } ;
         if  (!CLIENT.CONNNECT(GETF("SERVER").getText()) ) {             CLIENT=null;             return;         }
               B[2].setText(b22);
               B[3].setEnabled(true);
               B[4].setEnabled(true);
                                System.out.println("Соединение "+GETF("SERVER").getText());
        }else { //разъединить
               if (CLIENT!=null) {         CLIENT.DISCONNNECT();        }
               B[2].setText(b21);
        B[3].setEnabled(false);
        B[4].setEnabled(false);
                                System.out.println("Разъединение "+GETF("SERVER").getText());
             }
        }
        if ("B3".equals(name)) { //Подписка на топик
            try {
                if (CLIENT.SUBSCRIBE(GETF("TOPIC_SUB").getText(),3000 )) {
                    CLIENT.startTimer(1500);
                                //System.out.println("Подписан "+GETF("TOPIC_SUB").getText());
                } 
            } catch (Exception ex) {
                                System.err.println(ex.toString());
            }
        }
        
        if ("B4".equals(name)) { // публикации
            String key =Long.toString(System.nanoTime());
         if (CLIENT.SEND(GETF("TOPIC_PUB").getText(),key,GETT("MSG").getText()) ) {
                                System.out.println("Публикация "+GETF("TOPIC_PUB").getText());
                                System.out.println("Ключ "+key);
                                System.out.println(GETT("MSG").getText());
         }
        }
        if ("B5".equals(name)) { // очистить
         GETT("MSGR").setText("");
        }
        if ("B6".equals(name)) { // json в класс
            
//           Gson gson = new Gson();
//           prg.Cj.CLASS4 murzik = gson.fromJson(GETT("MSG").getText(), prg.Cj.CLASS4.class);
          // prg.Cj.CLASS4 r = new prg.Cj.CLASS4();
           
          // System.out.println(murzik.toString());
            P.DOCORRECT("Введите имя класса",new Object[]{"Название:",V.TYPE_CHAR,"","C0001_"});
            if (V.PARAMOT == null || V.PARAMOT[0].equals("F")) {
                return;
                        };
        String STRIN=FF.ALLCLEAR(GETT("MSG").getText()); //ЧИСТММ ОТ ПРОБЕЛОВ И КОРЕТКИ                    
        String STROUT=TO_CLASS(STRIN,0,V.PARAMOT[1]);
        System.out.println(STROUT);
        FF._CLIPTEXT(STROUT);
        //prg.Cj.CLASS4 r= Cj.CLASS4(); 
        }
    }

    








}//////////////////////
