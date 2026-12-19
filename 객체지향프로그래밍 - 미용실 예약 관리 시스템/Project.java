import java.util.Scanner;
import java.util.Random;
import java.util.*;

//System.out.println("");
// vip 손님에게 할인적용. 랜덤으로 난수 생성-> 해당하는 손님에게 가격의 10% 할인.

abstract class Person{
	  protected String name;
	  protected String day;
	  protected int time;
	 
	  // 생성자 오버로딩-> 다형성
	  Person(String name){
	    this.name=name;
	  } //designer가 사용
	  
	  Person(){} // customer 사용
	  
	  abstract void time_reserve(); //(추상화-> 다형성) d: 시간 예약 현황 보여주기, c: 시간 예약하기 
	  
}
	
class Designer extends Person{
	  //상속받은 day: 손님이 고른 날짜 저장
	  //상속받은 time: 손님이 고른 시간 저장
	  private String intro; //소개글
	  private String gender;
	  private double count=1;// 총 평점수
	  private double grade;//실제 평점
	  private double sum=0; //총합
	  private int t_flag; //손님이 고른 예약시간의 인덱스 
	  private int d_flag; //손님이 고른 예약날짜의 인덱스 
	  boolean possible=true; //디자이너의 예약시간이 다 찬 경우 false
	  private String[] randomDays;
	  private int[][] scheduleTable;
	  
	  
	  Designer(String name, String gender, String intro){ 
		  	super(name);
	        this.gender=gender;
	        this.intro=intro; 
	        generateSchedule();
	        this.grade = 4.3 + new Random().nextDouble() * 0.6;  // 4.3~4.9 사이 평점
			sum = grade;
			count++;
	   }
	  
	  // 날짜&시간 초기화 -> gpt가 도와줌
	  void generateSchedule() {
		    Random rand = new Random();
		    randomDays = new String[3];
		    scheduleTable = new int[3][];

		    Set<Integer> usedDays = new HashSet<>();// 날짜 중복 방지용


		    int[] days = new int[3]; // 날짜를 숫자로 따로 저장
		    int i = 0;
		    while (i < 3) {
		        int _day = 18 + rand.nextInt(5); // 18~22
		        if (usedDays.contains(_day)) continue;// 중복이면 건너뛰기

		        usedDays.add(_day);
		        days[i] = _day; // 숫자 저장

		        int len = 3 + rand.nextInt(2); // 3 or 4개 시간

		        Set<Integer> timeSet = new TreeSet<>();// 중복 제거 + 정렬 자동
		        while (timeSet.size() < len) {
		            timeSet.add(9 + rand.nextInt(10)); // 9~18
		        }
		     // Set → 배열로 변환
		        scheduleTable[i] = timeSet.stream().mapToInt(Integer::intValue).toArray();
		        i++;
		    }

		    // 날짜 기준으로 정렬 (버블 정렬 방식)
		    for (int j = 0; j < 2; j++) {
		        for (int k = j + 1; k < 3; k++) {
		            if (days[j] > days[k]) {
		                // 날짜 바꾸기
		                int tempDay = days[j];
		                days[j] = days[k];
		                days[k] = tempDay;

		                // 시간표도 같이 바꾸기
		                int[] tempSchedule = scheduleTable[j];
		                scheduleTable[j] = scheduleTable[k];
		                scheduleTable[k] = tempSchedule;
		            }
		        }
		    }

		    // 문자열 형태로 날짜 저장
		    for (int j = 0; j < 3; j++) {
		        randomDays[j] = "5/" + days[j];
		    }
		}
	  //날짜 보여주기
	  void showDays() {
		  System.out.print("\n"+name+" 헤어디자이너의 예약가능 날짜: ");    
		  for (int i=0;i<randomDays.length;i++) {
			  System.out.print(randomDays[i]);
			  if(i!=randomDays.length-1) System.out.print(", ");
			  
		  }
		  System.out.println();
	  }
	  
	  //예약 가능 시간 확인해서 보여주기
	  @Override
	  void time_reserve(){
		  boolean ch=false; // 가능한 시간인지 판단하는 필드
		  int c_day=0; //이 메소드에서 선택된 날짜의 인덱스
		  // 날짜에 대해 디자이너가 예약을 받을 수 있는지 검사 - day필드에 손님이 고른 날짜 저장
		  for (int i = 0; i < 3; i++) {
		        if(randomDays[i].equals(day)) {
		        	if(scheduleTable[i].length!=0) { 
		        		c_day=i; 
		        		ch=true;
		        		break;  
		        	}
		  		}
	 	 	}        
		  if(ch==true) {
				System.out.println("\n[예약 가능 일정표]");
		        System.out.print(randomDays[c_day] + ": ");
		        
		        for (int t=0 ; t<scheduleTable[c_day].length ; t++) {
		        	System.out.print(scheduleTable[c_day][t]+"시");
					if(t!=scheduleTable[c_day].length-1) System.out.print(", ");
		        }
		        System.out.println();
				    
		  }
		  else {
			  System.out.print("\n예약 가능한 시간이 없습니다.");
			  possible=false;
		  }
		  System.out.println("");		  
	  }
	  
	  void profile(){
	     //간단한 프로필, 3줄정도 작성. 디자이너마다 받아서 저장
	     System.out.println("이름: "+name);
	     System.out.println("성별: "+gender);
	     System.out.println("자기소개: "+intro);
	     System.out.println("평점: "+String.format("%.1f",grade));
	  }
	  void renewGrade(double n){
	     sum+=n;
	     double result= sum/count;
	     grade=result;
	     count++;
	  }
	  // 손님이 가능한 날짜를 선택했는지 확인
	  boolean day_reserve() {
		  try {

			  d_flag=-1;
			  
				 for (int j=0;j<randomDays.length;j++) {
			    	 if(randomDays[j].equals(this.day)) {
			    		d_flag=j;
				    	}
				     }
				 
			     if(d_flag!=-1)
			    	 return true;
			     else
			    	 return false;
		  }catch(InputMismatchException e) {
			  return false;
		  }
	  }
	  // 손님이 가능한 시간을 선택했는지 확인
	  boolean t_reserve(){
		 t_flag=-1;
		 
		     for(int i=0;i<scheduleTable[d_flag].length;i++) {
		    	 if(scheduleTable[d_flag][i]==this.time) {
		    		t_flag=i;
		    	 }
		     	}
		     
	     if(t_flag!=-1)
	    	 return true;
	     else
	    	 return false;
	  }
	  //변경된거 예약에 반영하기
	  void updateReserve() {
		  int[] array=new int[scheduleTable[d_flag].length-1];
		  for(int i=0,j=0;i<scheduleTable[d_flag].length;i++) {
			  if(i==t_flag) {
				  continue;
			  }
			  array[j]=scheduleTable[d_flag][i];
			  j++;
		  }
		  scheduleTable[d_flag]=array;
	  }
	  
	  void day_setter(String day){
	    this.day=day;
	  }
	  void time_setter(int time){
	    this.time=time;
	  }
	}
	
class Customer extends Person{
		Scanner scan= new Scanner(System.in);
		String number;
		private String d_name;// 손님이 선택한 디자이너 이름
		private String shop="행복헤어샵";
		private int price;
		private String style;
		private int vip; //vip 판단하는 난수
		private String password;
		
		void chooseDay() {
			System.out.print("예약할 날짜를 입력하세요(예:5/18) : ");
			String x=scan.next();
			this.day=x;
		}
		@Override
		void time_reserve() {
			System.out.print("예약할 시간을 입력하세요(예: 오후 2시-> 14로 입력)  : ");
			int y=scan.nextInt();
			this.time=y;
		}
		
		int chooseStyle(int maxOption) {
			int choice = -1;
			while (true) {
				System.out.print("시술할 메뉴의 번호를 입력해주세요: ");
				try {
					choice = scan.nextInt();
					if (choice >= 1 && choice <= maxOption) break;
					else System.out.println("올바른 번호를 입력해주세요 (1 ~ " + maxOption + ").");
				} catch (InputMismatchException e) {
					System.out.println("숫자만 입력해주세요.");
					scan.nextLine();
				}
			}
			return choice;
		}
		
		double evaluateDesigner() {
			double x = -1;
			while (true) {
				try {
					System.out.print("\n디자이너 평점입력(0~5 입력): ");
					x = Double.parseDouble(scan.next());
					if (x >= 0 && x <= 5) break;
					else System.out.println("※ 0에서 5 사이의 값을 입력해주세요.\n");
				} catch (NumberFormatException e) {
					System.out.println("※ 숫자 형식으로 입력해주세요.\n");
				}
			}
			return x;
		}
		// VIP로 결제 할지 확인하는 메소드
		boolean payVIP() {
			System.out.println("VIP 등급 결제를 위해 본인확인을 진행합니다.");
			System.out.println("(VIP 고객은 10% 할인됩니다)\n");
		    
		    while(true) {
		    	System.out.print("이름을 입력하세요: ");
			    String inputName = scan.next();
			    System.out.print("비밀번호를 입력하세요: ");
			    String inputPw = scan.next();
			    if(this.name.equals(inputName) && this.password != null && this.password.equals(inputPw)) {
			    	return true;
			    }
			    System.out.println("이름 또는 비밀번호가 틀렸습니다.");
			    System.out.print("(다시 입력하기-> 0, 일반 등급 결제-> 1) 입력하세요 ...........");
			    int n= scan.nextInt();
			    if(n==1) {
			    	return false;
			    }
			}
		}
		
		// 예약 내용 보여주기(vip 등급에 따라 할인 구현)
		void finalCheck(boolean ck) {
			boolean isVIP = vip >= 6 && ck;
		    int finalPrice = isVIP ? (int)(price * 0.9) : price;
		    System.out.println("\n--------------예약 내용------------\n");
		    System.out.println("날짜: "+ day+"\n시간: "+time+"시"+
		            "\n가격: "+finalPrice +"원"+ (isVIP ? " (VIP 할인 적용됨)" : "")+ 
		            "\n시술메뉴: "+style+"\n         [고객 등급: " + (isVIP ? "VIP" : "일반") + "]"+"\n-------------------------------------\n");
		}
		//결제 및 최종 예약현황 보여주기
		void pay(boolean ck) {
			System.out.println("\n결제 되었습니다!!\n");
			System.out.println("---------------최종 예약 현황------------");
			boolean isVIP = vip >= 6 && ck;
		    int finalPrice = isVIP ? (int)(price * 0.9) : price;
		    String receipt="예약자 이름: "+name+"\n전화번호: "+number+"\n\n날짜: "+ day+"\n시간: "+time+"시\n"+
					"미용실: "+shop+"\n디자이너: "+d_name+"\n시술: "+style+"\n가격: "+finalPrice+"원" + (isVIP ? " (VIP 할인 적용됨)" : "")
					+"\n         [고객 등급: " + (isVIP ? "VIP" : "일반") + "]"+"\n-------------------------------------\n";
			System.out.println(receipt);	
		}	
		
		
		String day_getter() {
			return day;
		}
		int time_getter() {
			return time;
		}
		void price_setter(int n) {
			price=n;
		} 
		void designer_setter(String n) {
			d_name=n;
		}
		void style_setter(String style) {
			this.style=style;
		}
		// VIP 랜덤하게 선정
		boolean set_VIP() {
			Random rand=new Random();
			vip=rand.nextInt(10);
			return vip>=6 ? true:false;
		}
		
		void set_password(String pass) {
			this.password=pass;
		}
		
	}

class HairShop{
	//미리 초기화 해야하는 필드
	private String[] style= {"남성컷트","여성커트","다운펌","일반펌","볼륨매직","앞머리펌"}; 
	private int[] price= {15000,18000,20000,50000,30000,25000};
	
	void shop() {
		String s="# 소개: 안녕하세요, 행복헤어샵은 서울시 노원구 광운로에 위치하고 있습니다.\n"
				+ "만족감 높은 스타일을 위한 최선의 선택\n"
				+"지금 바로 예약 하세요!";		
		System.out.println(s);
	}
	
	void showPrice() {
		System.out.println("번호. 시술메뉴 : 가격\n");
		for(int i=0;i<style.length;i++) {
			System.out.println((i+1)+". "+style[i]+" : "+price[i]);	
		}
	}
	
	int price_getter(int n) {
		return price[n-1];

	}
	
	String style_getter(int n) {
		return style[n-1];
	}
	
}
	
public class Project {

	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		
		// 객체생성- 디자이너객체를 그룹으로 생성
		Designer[] group= {
				new Designer("윤성근","여성","친절한 설명과 저렴한 가격으로 시술해드립니다"),
				new Designer("박지민","남성","트렌디한 스타일 원하시는 분 오세요"),
				new Designer("이태윤","여성","1:1 맞춤 스타일 전문 헤어디자이너입니다"),
				new Designer("최찬영","남성","당신의 헤어스타일을 위한 최고의 선택")
		};
		Customer c=new Customer();
		HairShop h=new HairShop();
		String finalCheck; 
		int d_check; //디자이너 번호 예외처리에 쓰는 변수
		int p_check; // 가격 번호 예외처리에 쓰는 변수
		boolean check_VIP=false; //현재 고객의 VIP 판단
		
		
		
		
		while(true) {
			finalCheck="0";
			d_check=p_check=0;
			
			System.out.println("\n*******************     초기화면    ****************************");
			System.out.print("선택하세요(예약하기: 0, 디자이너 평점주기: 1, 종료하기: 2) >>> ");
			String choose=scan.next();
			System.out.println("");
			
			if (choose.equals("1")) {
				while(true) {
					Designer d;
					
					//디자이너 소개&선택
					System.out.println("-------------------   디자이너 목록   ------------------\n");
					
					for (int i=0;i<group.length;i++) {
						System.out.println((i+1)+"번 디자이너");
						group[i].profile(); 
						System.out.println("\n");
					}
					
					System.out.print("평점을 줄 디자이너를 선택하세요: ");
					
					int _userChoose = -1;

					while (true) {
						try {
							System.out.print("디자이너 번호를 입력하세요: ");
							_userChoose = scan.nextInt() - 1;

							if (_userChoose >= 0 && _userChoose < group.length) {
								d=group[_userChoose];
								break; // 올바른 입력 → 반복 종료
							} else {
								System.out.println("잘못된 번호입니다. 다시 입력하세요.");
							}
						} catch (InputMismatchException e) {
							System.out.println("숫자만 입력해주세요.");
							scan.nextLine();
						}
					}
						
					//평점주기
					d.renewGrade(c.evaluateDesigner());
					System.out.println("평점이 반영되었습니다.");
					break;
				}	
			} else if (choose.equals("0")) {
				System.out.print("이름을 입력하세요: ");
				c.name=scan.next();
				System.out.print("전화번호를 입력하세요: ");
				c.number=scan.next();
				
				//VIP 설정
				if(c.set_VIP()) {
					System.out.println("당신은 VIP 고객등급 입니다.");
					System.out.print("비밀번호를 설정하세요: ");
					c.set_password(scan.next());
					check_VIP=true;
				}
				// 여러 디자이너중 선택된 디자이너를 가리킬 참조변수
				Designer d;
				
				while (true) {
					if(finalCheck.equals("1")) break;
					if(d_check==1||p_check==1) break;
					System.out.println("");
					
					//미용실 소개
					h.shop();
					System.out.println("\n\n");
					
					//디자이너 소개&선택
					System.out.println("-------------------   디자이너 목록   ------------------\n");
					for (int i=0;i<group.length;i++) {
						System.out.println((i+1)+"번");
						group[i].profile(); 
						System.out.println("\n");
					}
					
					//예외처리- 디자이너 번호  
					int userChoose = -1;

					while (true) {
						try {
							System.out.print("디자이너 번호를 입력하세요: ");
							userChoose = scan.nextInt() - 1;

							if (userChoose >= 0 && userChoose < group.length) {
								break; // 올바른 입력 → 반복 종료
							} else {
								System.out.println("잘못된 번호입니다. 다시 입력하세요.");
							}
						} catch (InputMismatchException e) {
							System.out.println("숫자만 입력해주세요.");
							scan.nextLine();
						}
					}

					d=group[userChoose];
					c.designer_setter(group[userChoose].name);
					
					while (true){
						//날짜 선택
						d.showDays();
						c.chooseDay();
						d.day_setter(c.day_getter());
						
						// 가능한 날짜에서 선택했는지 검사
						boolean y=d.day_reserve();
						if (y==false) {
							System.out.println("\n      !!잘못 입력하였습니다!!");
							System.out.println("      !!날짜를 다시 선택하세요!!");
							continue;
						}
						
						
						//예약가능현황 보여주기& 예약 가능 여부 판단
						d.time_reserve();
						if (d.possible==false) break;
						
						//시간 선택 
						c.time_reserve();
						d.time_setter(c.time_getter());
						
						// customer가 가능한 시간들중에서 선택했는지 확인
						boolean x=d.t_reserve();
						
						// false 이면 다시 날짜 선택
						if (x==false) {
							System.out.println("\n      !!잘못 입력하였습니다!!");
							System.out.println("\n      !!날짜/시간을 다시 선택하세요!!");
							continue;
						}
						break;
					}
					//디자이너가 예약이 다 찼을때.
					if (d.possible==false) {
						break;
					}
					
					//가격표 보여주기&시술선택
					System.out.println("\n------------시술메뉴----------");
					h.showPrice();
					System.out.println("----------------------------");
					
					int n=c.chooseStyle(6);
					
					
					c.price_setter(h.price_getter(n));
					c.style_setter(h.style_getter(n));
					
					
					//VIP 확인
					if(check_VIP) {
						if(c.payVIP()) {
						c.finalCheck(true);
						}
						else {
							c.finalCheck(false);
							check_VIP=false;
						}
					}
					else {
						c.finalCheck(false);
						check_VIP=false;
					}
					//뒤로가기
					System.out.print("\n최종 결제 하시겠습니까?(계속하기->0, 결제 취소하기->1) ..........     ");
					finalCheck=scan.next();
					if (finalCheck.equals("1")) {
						continue;
					}
					
					// 결제하기
					c.pay(check_VIP);	
					
					// 예약 취소
					System.out.print("\n예약을 취소하시겠습니까?(아니요->0, 예약 취소하기->1)..........     ");
					String y=scan.next();
					if (y.equals("1")) {
						System.out.println("\n --- 예약이 취소되었습니다 ---");
						break;
						}
					
					//디자이너에게 예약결과 반영
					d.updateReserve();
					System.out.println("시술 후 평점을 남겨주세요~");
					break;
					}
			} else{
				System.out.println("종료되었습니다.");
				break; 
			}
		}		
	}
}






