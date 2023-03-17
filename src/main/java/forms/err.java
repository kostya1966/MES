package forms;
import elements.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;
    
public class err extends Formr {
 private final String AL1="err";
public err() {  
    super("err","Протокол сообщений об ошибках ",800,200); 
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
     B[0] =P.addobjB(this, "B0", "Удалить все", "Удаляет из таблицы все записи"); 
     B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2"); 
     G[0] =P.addobjG(this,"ERR",1,1,880, 500); 
     //B[0].setVisible(false); // при создании кода программно 
     B[1].setVisible(false); // при создании кода программно
     CH[0] = P.addobjCH(this, "CH0", "Автообновление "+FF.DATETIMES());     //обновление данных грида
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
//   GRID.FREAD="err_K";//форма корректуры
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
     GRID.QUERY_MESS=false; //не опказывать сообщение запроса данных
    }
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
         String C[]={"Номер записи","Имя класса","Метод класса","Номер строки","Сообщение","Время ввода для локального","Время сервера ввода записи","Время закрытия сообщения","MAC адрес","Версия ПО"};
         String F[]={"id","classname","methodname","nstr","mess","date_l","date_s","date_z","mac","ver"};
         int S[]={48,146,106,56,524,128,125,119,126,57};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
    String SELE="SELECT *  FROM err ORDER BY ID DESC";
    return SELE;
  }
    
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, this.getHeight()-80);
        }        
     locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[1],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[32],B[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(CH[0],B[32],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     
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
     }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B0".equals(name)) {//Для кнопки BO
          if (P.MESSYESNO("Удалить данные  ?")!=0) {
              return ;
          }
            V.SELE = "" ;
            V.SELE=V.SELE+"DELETE FROM err  ;"+"\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            QUERY(G[0]);             
            G[0].SETFOCUS();            
             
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
