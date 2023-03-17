package forms;
import elements.*;
import prg.A;
import prg.P;
import prg.V;
public class CONFIG_K extends Formr_k {
 private final String AL1="CONFIG_L";
// private final String REL=A.GETVALS(AL1+".REL"); 
  public CONFIG_K()  {
    super("CONFIG_K","Редактирование записи",700,600); //Вызов конструктора от базового класса 
}
    
  @Override
  public void LOAD_OBJ(){
  //примеры    L[i].SETICON();-картинка книжки  F[i].SETSELECTON(true);-автовыделение текста  F[i].SETSQLUPDATE(false);-не обновляется  
  //F[i].SETSPACE_LEFT(false);-без левых пробелов 
 int i=-1;
 i++; L[i]=P.addobjL(this,"LID", "Номер конфигурации:");
      F[i]=P.addobjF(this,"ID", "", 40, 30);
      F[i].SETTHISKEY(true);      //ключевое поле ;
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("9999999999");      //маска ввода ;
i++; L[i]=P.addobjL(this,"LTEXT", "Описание конфигурации:");
      F[i]=P.addobjF(this,"TEXT", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LMQTT_CONT_SUB", "MQTT Имя топика получения запроса (подписка):");
      F[i]=P.addobjF(this,"MQTT_CONT_SUB", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LMQTT_CONT_PUB", "MQTT Имя топика отправки запроса (публикации):");
      F[i]=P.addobjF(this,"MQTT_CONT_PUB", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LMQTT_SERVER", "Адрес сервера MQTT:");
      F[i]=P.addobjF(this,"MQTT_SERVER", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LPATH_PLAN", "URL запроса плана запуска (ТМ,json данных):");
      F[i]=P.addobjF(this,"PATH_PLAN", "", 350, 30);
 i++; L[i]=P.addobjL(this,"LPATH_SOP", "URL запроса справочника операций:");
      F[i]=P.addobjF(this,"PATH_SOP", "", 350, 30);
 i++; L[i]=P.addobjL(this,"LPATH_TT", "URL запроса тех.маршрута:");
      F[i]=P.addobjF(this,"PATH_TT", "", 350, 30);
 i++; L[i]=P.addobjL(this,"LTIMER_PLAN", "Интервал запроса плана м.с.:");
      F[i]=P.addobjF(this,"TIMER_PLAN", "", 50, 30);
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("9999999999");      //маска ввода ;
 i++; L[i]=P.addobjL(this,"LTIMER_RUN", "Интервал запроса оборудования м.с.:");
      F[i]=P.addobjF(this,"TIMER_RUN", "", 50, 30);
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("9999999999");      //маска ввода ;
 i++; L[i]=P.addobjL(this,"LMQTT_SERV_SUB" ,"Имя топика управоение приложением (подписка MQTT)");
      F[i]=P.addobjF(this,"MQTT_SERV_SUB", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LKAFKA_SERVER" ,"Адрес сервера KAFKA");
      F[i]=P.addobjF(this,"KAFKA_SERVER", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LKAFKA_SUB" ,"Топик подписки KAFKA");
      F[i]=P.addobjF(this,"KAFKA_SUB", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LKAFKA_TIMER", "Интервал опроcа подписки KAFKA м.с.:");
      F[i]=P.addobjF(this,"KAFKA_TIMER", "", 50, 30);
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("9999999");      //маска ввода ;
 i++; L[i]=P.addobjL(this,"LKAFKA_GROUP_ID" ,"Группа подписки KAFKA");
      F[i]=P.addobjF(this,"KAFKA_GROUP_ID", "", 250, 30);
 i++; L[i]=P.addobjL(this,"LHTTP_PORT", "Порт Web Server:");
      F[i]=P.addobjF(this,"HTTP_PORT", "", 50, 30);
      F[i].SETTYPE(V.TYPE_NUMERIC);      //числовые данные ;
      F[i].SETINPUTMASK("9999999");      //маска ввода ;
 i++; L[i]=P.addobjL(this,"LPATH_ORDER" ,"REST запрос на получение списка заказов за период дат");
      F[i]=P.addobjF(this,"PATH_ORDER", "", 450, 30);
       
    
if (V.U_I_D>1 || A.RECCOUNT(AL1)>0){//если корректура или удаление
   GETF("ID").SETVALUE(A.GETVAL(AL1+".ID"));
   GETF("MQTT_CONT_SUB").SETVALUE(A.GETVAL(AL1+".MQTT_CONT_SUB"));
   GETF("MQTT_CONT_PUB").SETVALUE(A.GETVAL(AL1+".MQTT_CONT_PUB"));
   GETF("MQTT_SERVER").SETVALUE(A.GETVAL(AL1+".MQTT_SERVER"));
   GETF("PATH_PLAN").SETVALUE(A.GETVAL(AL1+".PATH_PLAN"));
   GETF("PATH_SOP").SETVALUE(A.GETVAL(AL1+".PATH_SOP"));
   GETF("PATH_TT").SETVALUE(A.GETVAL(AL1+".PATH_TT"));
   GETF("TIMER_PLAN").SETVALUE(A.GETVAL(AL1+".TIMER_PLAN"));
   GETF("TIMER_RUN").SETVALUE(A.GETVAL(AL1+".TIMER_RUN"));
   GETF("TEXT").SETVALUE(A.GETVAL(AL1+".TEXT"));
   GETF("MQTT_SERV_SUB").SETVALUE(A.GETVAL(AL1+".MQTT_SERV_SUB"));
   GETF("KAFKA_SERVER").SETVALUE(A.GETVAL(AL1+".KAFKA_SERVER"));
   GETF("KAFKA_SUB").SETVALUE(A.GETVAL(AL1+".KAFKA_SUB"));
   GETF("KAFKA_SUB").SETVALUE(A.GETVAL(AL1+".KAFKA_SUB"));
   GETF("KAFKA_TIMER").SETVALUE(A.GETVAL(AL1+".KAFKA_TIMER"));
   GETF("KAFKA_GROUP_ID").SETVALUE(A.GETVAL(AL1+".KAFKA_GROUP_ID"));
   GETF("HTTP_PORT").SETVALUE(A.GETVAL(AL1+".HTTP_PORT"));
   GETF("PATH_ORDER").SETVALUE(A.GETVAL(AL1+".PATH_ORDER"));
   
}
//  RDERS(,GETF("ID"),GETF("MQTT_CONT_OT"),GETF("MQTT_CONT_TO"),GETF("MQTT_SERVER"),GETF("PATH_PLAN"),GETF("PATH_SOP"),GETF("PATH_TT"),GETF("TIMER_PLAN"),GETF("TIMER_RUN"),GETF("TEXT")); //порядок перехода фокуса между элементами
}
    
//расположение объектов относительно друг друга выполняется также при изменении размеров формы 
 @Override
 public void LOC_ABOUT() {
 LOCOBJR=null; LOCOBJD=null; int xy=10;
 locd(GETL("LID"),xy);  locr(GETF("ID"),0) ;          
 locd(GETL("LMQTT_CONT_SUB"),xy) ;  locr(GETF("MQTT_CONT_SUB"),0) ;        
 locd(GETL("LMQTT_CONT_PUB"),xy) ;  locr(GETF("MQTT_CONT_PUB"),0) ;        
 locd(GETL("LMQTT_SERVER"),xy) ;  locr(GETF("MQTT_SERVER"),0) ;        
 locd(GETL("LPATH_PLAN"),xy) ;  locr(GETF("PATH_PLAN"),0) ;        
 locd(GETL("LPATH_SOP"),xy) ;  locr(GETF("PATH_SOP"),0) ;        
 locd(GETL("LPATH_TT"),xy) ;  locr(GETF("PATH_TT"),0) ;        
 locd(GETL("LTIMER_PLAN"),xy) ;  locr(GETF("TIMER_PLAN"),0) ;        
 locd(GETL("LTIMER_RUN"),xy) ;  locr(GETF("TIMER_RUN"),0) ;        
 locd(GETL("LTEXT"),xy) ;  locr(GETF("TEXT"),0) ;        
 locd(GETL("LMQTT_SERV_SUB"),xy) ;  locr(GETF("MQTT_SERV_SUB"),0) ;        
 locd(GETL("LKAFKA_SERVER"),xy) ;  locr(GETF("KAFKA_SERVER"),0) ;        
 locd(GETL("LKAFKA_SUB"),xy) ;  locr(GETF("KAFKA_SUB"),0) ;        
 locd(GETL("LKAFKA_TIMER"),xy) ;  locr(GETF("KAFKA_TIMER"),0) ;        
 locd(GETL("LKAFKA_GROUP_ID"),xy) ;  locr(GETF("KAFKA_GROUP_ID"),0) ;        
 locd(GETL("LHTTP_PORT"),xy) ;  locr(GETF("HTTP_PORT"),0) ;        
 locd(GETL("LPATH_ORDER"),xy) ;  locd(GETF("PATH_ORDER"),0) ;        
  
 
}
    
  @Override    
  public void OPEN(){
   F[0].requestFocus(); //фокус по умолчанию
  }
    
  @Override
  public void CLICK_ALL(String name) {
 //     if ("bok".equals(name) && V.U_I_D==1) { //выполнить до сохранения если ввод записи 
 //      int REL=A.GETMAXREL(AL1)  ;// НАХОДИМ СЛЕДУЮЩИЙ НОМЕР ОТ МАКСИМАЛЬНОГО          
 //      if (REL<0) {return;} //ЕСЛИ ОШИБКА ВЫПОЛНЕНИЯ 
 //      GETF("REL").SETVALUE(REL); 
 //     }
      super.CLICK_ALL(name);
          }   
           @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM CONFIG WHERE ID=" + GETF("ID").getText();// для обновления записи
        return V.SELE;
    }
    @Override
    public void DBLCLICK_ALL(String name) {
      //  VM.DBLCLICK_ALL(THISFORM,name);
        }
    @Override
    public boolean VALID_ALL(String name) {
        return true;
    }
    
    
    
    
     }//окнчание класса
    
