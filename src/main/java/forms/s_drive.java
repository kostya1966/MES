package forms;
import elements.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;
    
public class s_drive extends Formr {
 private final String AL0="s_drive1";
 private final String AL1="s_drive2";
 private final String AL2="s_drive3";
 
public s_drive() {  
    super("s_drive","Справочник технологических маршрутов ",1000,500); 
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
     G[2] =P.addobjG(this,AL2,1,1,880, 500); 
     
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
      GRID.FREAD="";//форма корректуры
      GRID.ENABLE_INSERT=false;
     }
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
     if (GRID.getName().equals(AL2)) {
      GRID.HEADERH=60;
     }
          
    }
    
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
   if (GRID.getName().equals(AL0)) {
         String C[]={"ID ТМ","Артикул","Размер","Время формирования","Пользователь"};
         String F[]={"id_drive1","art","asize","date_s","pc_s"};
         int S[]={42,65,54,212,87};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   if (GRID.getName().equals(AL1)) {
         String C[]={"Номер детали","Обозн. детали","Полупара","Название детали","Кожа тип","Кожа цвет","Кожа рисунок","Деталей в полупаре","ID записи ТМ","ID записи Детали"};
         String F[]={"detail_id","detail_code","pair","detail_name","material_type","material_color","material_picture","count_in","id_drive1","id_drive2"};
         int S[]={40,60,40,403,100,100,91,70,40,40};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   if (GRID.getName().equals(AL2)) {
         String C[]={"Номер п.п.","Код операции","Название операции","Код типа операции","Название типа операции","Название типа оборудование отправителя","Название типа оборудование получателя","ID записи ТМ","ID записи Детали","ID записи операции","От код типа об-я","К код типа об-я"};
         String F[]={"npp","code_op","name_op","id_type_op","name_type_op","eq_ntype_source","eq_ntype_target","id_drive1","id_drive2","id_drive3","eq_type_source","eq_type_target"};
         int S[]={47,65,321,40,90,102,93,40,51,40,30,30};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
           if (GRID.getName().equals(AL0)) {
             V.SELE="SELECT *  FROM s_drive1 ORDER BY art,asize,id_drive1 desc";
           }
           if (GRID.getName().equals(AL1)) {
             V.SELE="SELECT *  FROM s_drive2 WHERE id_drive1=" +A.GETVALSQL(AL0+".id_drive1")+" ORDER BY detail_name";
           }
           if (GRID.getName().equals(AL2)) {
             V.SELE="SELECT *  FROM s_drive3_v WHERE id_drive2=" +A.GETVALSQL(AL1+".id_drive2")+" ORDER BY npp";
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
            G[0].SCROLL.setBounds(1, 1, this.getWidth()/10*2, (this.getHeight()-80));
        }        
      if (G[1].SCROLL!=null) {
            G[1].SCROLL.setBounds(G[0].SCROLL.getX()+G[0].SCROLL.getWidth(), 1, this.getWidth()/10*3, (this.getHeight()-80));
        }        
      if (G[2].SCROLL!=null) {
            G[2].SCROLL.setBounds(G[1].SCROLL.getX()+G[1].SCROLL.getWidth(), 1, this.getWidth()/10*5, (this.getHeight()-80));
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
        if (GRID.getName().equals(AL1)) {
            QUERY(G[2]);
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
