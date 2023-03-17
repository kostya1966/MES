package forms;
import elements.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;
    
public class st_eq extends Formr {
 private final String AL0="st_eq";
 private final String AL1="st_eq_op";
 
public st_eq() {  
    super("st_eq","Справочник оборудования ",1000,500); 
        timer1= new Timer( 3000 , new ActionListener() {
        @Override
           public void actionPerformed(ActionEvent e) {
            QUERY(G[0]);             
            CH[0].setText("Автообновление "+FF.DATETIMES());
               }
       } );
    
}
    
    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    //P.WRITE_INFO("Сообщение в инфопанели");        
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
     B[0] =P.addobjB(this, "B0", "Кнопка 1", "Описание работы кнопки 1"); 
     B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2"); 
     G[0] =P.addobjG(this,AL0,1,1,880, 500); 
     G[1] =P.addobjG(this,AL1,1,1,880, 500); 
     
     B[0].setVisible(false); // при создании кода программно 
     B[1].setVisible(false); // при создании кода программно
     CH[0] = P.addobjCH(this, "CH0", "Автообновление "+FF.DATETIMES());     //обновление данных грида
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
     GRID.QUERY_MESS=false; //не опказывать сообщение запроса данных
     if (GRID.getName().equals(AL0)) {
      GRID.TABLE="st_eq";
      GRID.FREAD="st_eq_k";//форма корректуры
      GRID.ENABLE_INSERT=false;
     }
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
    }
    
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
   if (GRID.getName().equals(AL0)) {
         String C[]={"Код обрудования","Модель оборудования","Инвентарный номер","Описание","Уровень производства","Признак участия (1-  on 0 - off)","Операций","Включена","Свободна","Статус","Время запроса статуса","Время формирования","Пользователь ввода","Остаток выполнения операции сек.","Процент выполнения операции"};
         String F[]={"eq_id","name","inv_n","text","level","run","count_op","bit_is_online","bit_is_ready","state","date_stat","date_s","pc_s","end_time_sec","persentage"};
         int S[]={62,88,86,212,87,84,65,64,65,54,126,143,114,70,70};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   if (GRID.getName().equals(AL1)) {
         String C[]={"Код операции","Название операции","Код типа операции","Название типа операции","Признак участия (1-  on 0 - off)","Время формирования","Пользователь ввода","Код обрудования","№ выполнения"};
         String F[]={"code_op","name_op","id_type_op","name_type_op","run","date_s","pc_s","eq_id","seq_index"};
         int S[]={68,351,76,224,109,136,100,100,100};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
           if (GRID.getName().equals(AL0)) {
             V.SELE="SELECT *  FROM st_eq_v ORDER BY eq_id";
           }
           if (GRID.getName().equals(AL1)) {
             V.SELE="SELECT *  FROM st_eq_op_v WHERE eq_id=" +A.GETVALSQL(AL0+".eq_id")+" ORDER BY code_op";
           }
           
    return V.SELE;
  }
    
   @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM st_eq_v WHERE eq_id=" +A.GETVALSQL(AL1+".eq_id");// для вызова при редактировании
        return V.SELE;
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, (this.getHeight()-80)/10*6);
        }        
      if (G[1].SCROLL != null) {
            G[1].SCROLL.setBounds(1, G[0].SCROLL.getHeight()-3, this.getWidth()- 20, (this.getHeight()-80)/10*4);
        }
      
     locate(B[0],null,V.LOC_LEFT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[1],B[0],V.LOC_RIGHT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[32],B[1],V.LOC_RIGHT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
     locate(CH[0],B[32],V.LOC_RIGHT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
    }
    
  @Override    
  public void OPEN(){
  G[0].SETFOCUS();
  }
    
    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
             if (GRID.FIELD[col-1].contains("BIT_")   ) {
                return false;
            }
        return super.ISEDIT(GRID, col); //по умолчанию запроещено false
    }
      @Override
     public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
        if (GRID.getName().equals(AL0)) {
            QUERY(G[1]);
            if (G[0] != null) {
                G[0].SETFOCUS();
            }
        }
         
     }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B0".equals(name)) {//Для кнопки BO
           }
        if ("B32".equals(name)) {//Для кнопки B32 при вызове как справочник для выбора значений
            V.PARAMOT = new String[]{"OK"};
            THISFORM.DESTROY();
        }
        if ("CH0".equals(name)) {//Включить 
              if (CH[0].GETVALUE()) { //если включили
                 timer1.start();
              }else{
                 timer1.stop();
              }
        }
        
    }
    
    
    
    
    
    
     }//окнчание класса
