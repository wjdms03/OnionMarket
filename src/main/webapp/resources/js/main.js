function validationFun(){
	console.log("회원가입 유효성 검사");
	
	//이름
	const mname = document.getElementById('mname');
	if(mname.value === ''){
		alert("이름을 입력하세요.");
		mname.focus();
		return false;
	}else{
		var exp = /^[가-힣]{2,5}$/;
		if(!exp.test(mname.value)){
			alert("이름은 최대 5자 이내로 입력하세요.");
			mname.focus();
			return false;
		}
	}
	
	//아이디 중복확인 여부
	let idcheck = document.getElementById('idchk');
	if(idcheck.value === "F"){
		alert("아이디 중복확인 해주세요.");
		return false;
	}
	
	//비밀번호
	const mpw = document.getElementById('mpw');
	if(mpw.value === ''){
		alert("비밀번호를 입력하세요.");
		mpw.focus();
		return false;
	}else{
		let exp = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*])[a-zA-Z\d!@#$%^&*]{8,}$/;
		if(!exp.test(mpw.value)){
			alert("비밀번호는 대소문자, 숫자, 특수기호(!@#$%^&*) 포함 8자 이상으로 작성하세요.");
			mpw.focus();
			return false;
		}
	}
	//비밀번호 일치여부 확인
	let mpw_chk = document.getElementById('mpw_chk');
	if(mpw.value !== mpw_chk.value){
		alert("비밀번호가 일치하지 않습니다.");
		mpw_chk.focus();
		return false;
	}else{
		//비밀번호 입력하면 입력창 막기
		//readOnly(데이터O), disabled(데이터X)
		//mpw.readOnly = true;
		//mpw_chk.readOnly = true;
	}
	
	//생년월일
	const mbirth = document.getElementById('mbirth');
	if(mbirth.value === ''){
		alert("생년월일을 입력하세요.");
		mbirth.focus();
		return false;
	}else{
		let exp = /^\d{4}-\d{2}-\d{2}$/;
		if(!exp.test(mbirth.value)){
			alert("YYYY-MM-DD 형식에 맞춰 작성하세요.");
			mbirth.focus();
			return false;
		}
	}
	
	//전화번호
	const mphone = document.getElementById('mphone');
	if(mphone.value === ''){
		alert("전화번호를 입력하세요.");
		mphone.focus();
		return false;
	}else{
		let exp = /^\d{3}-\d{4}-\d{4}$/;
		if(!exp.test(mphone.value)){
			alert("010-0000-0000 형식에 맞춰 작성하세요.");
			mphone.focus();
			return false;
		}
	}
	
	//메일
	const mmail = document.getElementById('mmail');
	if(mmail.value !== ''){
		let exp = /^[A-Za-z0-9_\.\-]+@[A-Za-z0-9\-]+\.[A-Za-z0-9\-]+/;
	    if(!exp.test(mmail.value)){
			alert("이메일 형식에 맞춰 작성하세요.");
			mmail.focus();
			return false; 
		}
	}
	
	document.memberForm.action = '/member/join';
	document.memberForm.method = 'post';
	document.memberForm.submit();
}

//아이디 중복확인
function idChk(){
	console.log("아이디 중복확인");
	
	//아이디 유효성검사
	const mid = document.getElementById('mid');
	if(mid.value === ''){
		alert("아이디를 입력하세요.");
		mid.focus();
		return false;
	}else{
		var exp = /^(?=.*[a-z])(?=.*[0-9])[a-z0-9]{5,15}$/;
		if(!exp.test(mid.value)){
			alert("아이디는 대소문자, 숫자 포함 5자 이상, 15자 이내로 작성하세요.");
			mid.focus();
			return false;
		}
	}
	
	//ajax : 비동기방식을 사용하기 위한 언어 
	//$ = document / {} = function
	let id = $("#mid").val();
	$.ajax({
		type : 'post',
		url : '/member/idchk',
		data : { mid : id },
		success : function(idchk){
			console.log("idchk >> " + idchk);
			if(idchk == 0){
				alert("사용 가능한 아이디입니다.");
				$("#idchk").val("T");
				mid.readOnly = true;
				return true;
			}else{
				alert("이미 존재하는 아이디입니다.");
				return false;
			}
		},
		error : function(err){
			console.log(err);
			alert("잘못된 접근입니다. ");
			return false;
		}
	});
}

function pwChk(){
	console.log("비밀번호 일치 확인");
	let mpw = document.getElementById('mpw');
	let mpw_chk = document.getElementById('mpw_chk');
	let mpwconfirm = document.querySelector('.pwConfirm');
	if(mpw.value !== mpw_chk.value){
		mpwconfirm.innerText = '비밀번호 불일치';
	}else{
		mpwconfirm.innerText = '';
	}
}

function login(form){
	let mid = document.getElementById("mid");
	if(mid.value === ''){
		alert("아이디를 입력해주세요.");
		return false;
	}	
	let mpw = document.getElementById("mpw");
	if(mpw.value === ''){
		alert("비밀번호를 입력해주세요.");
		return false;
	}
	form.action = "/login";
	form.method = "post";
}

function upValidFun(){
	console.log("회원수정 유효성검사");
	
	//이름
	const mname = document.getElementById('mname');
	if(mname.value === ''){
		alert("이름을 입력하세요.");
		mname.focus();
		return false;
	}else{
		var exp = /^[가-힣]{2,5}$/;
		if(!exp.test(mname.value)){
			alert("이름은 최대 5자 이내로 입력하세요.");
			mname.focus();
			return false;
		}
	}
	
	//생년월일
	const mbirth = document.getElementById('mbirth');
	if(mbirth.value === ''){
		alert("생년월일을 입력하세요.");
		mbirth.focus();
		return false;
	}else{
		let exp = /^\d{4}-\d{2}-\d{2}$/;
		if(!exp.test(mbirth.value)){
			alert("YYYY-MM-DD 형식에 맞춰 작성하세요.");
			mbirth.focus();
			return false;
		}
	}
	
	//전화번호
	const mphone = document.getElementById('mphone');
	if(mphone.value === ''){
		alert("전화번호를 입력하세요.");
		mphone.focus();
		return false;
	}else{
		let exp = /^\d{3}-\d{4}-\d{4}$/;
		if(!exp.test(mphone.value)){
			alert("010-0000-0000 형식에 맞춰 작성하세요.");
			mphone.focus();
			return false;
		}
	}
	
	//메일
	const mmail = document.getElementById('mmail');
	if(mmail.value === ''){
		alert("메일을 입력하세요.");
		mmail.focus();
		return false;
	}else{
		let exp = /^[A-Za-z0-9_\.\-]+@[A-Za-z0-9\-]+\.[A-Za-z0-9\-]+/;
	    if(!exp.test(mmail.value)){
			alert("이메일 형식에 맞춰 작성하세요.");
			mmail.focus();
			return false; 
		}
	}
	
	document.memberForm.action = '/member/up';
	document.memberForm.method = 'post';
	document.memberForm.submit();
		
}

//팝업창
function popup(){
	let popupEl = document.querySelector(".popup");
	console.log(popupEl);
	
	if(!popupEl.classList.contains('show')){
		popupEl.classList.add('show');
	}
}
//닫기
function closePopup(){
	let popupEl = document.querySelector(".popup");
	popupEl.classList.remove("show");
}

//비밀번호 일치 확인
function pwConfirm(){
	let mpw = document.getElementById('mpw').value;
	
	//jquery 문법
	let mid = $('#mid').val();
	if(mpw !== ''){
		$.ajax({
			type : 'post',
			url : '/pwConfirm',
			data : {
				mid : mid,
				mpw : mpw
			},
			success : function(data){
				console.log(data);
				if(data === 'true'){
					document.delForm.action = '/member/del';
					document.delForm.method = 'post';
					document.delForm.submit();
				}else if(data === "false"){
					alert("비밀번호를 다시 입력해주세요.");
					return false;
				}
			},
			error : function(err){
				console.log(err);
			}
		});
	}
}


//수정 유효성검사
function itemUpdate(){
	//제목
	const ititle = document.getElementById('ititle');
	if(ititle.value === ''){
		alert("제목을 입력하세요.");
		ititle.focus();
		return false;
	}
	
	//내용
	const icontent = document.getElementById('icontent');
	if(icontent.value !== ''){
		alert("내용은 5자 이상 입력하세요.");
		icontent.focus();
		return false;
	}
	
	
}

//상품 삭제
function itemDelete(){
   
    let ipw = $("#ipw").val();

    if(ipw === ""){
        alert("비밀번호를 입력하세요.");
        return;
    }

    $.ajax({
        type : "post",
        url : "/item/pkChk",
        data : {
            ino : ino,
            ipw : ipw
        },
        success : function(data){

            if(data === "true"){

                if(confirm("정말 삭제하시겠습니까?")){
                    $("#delForm")
                    .attr("action","/item/del")
                    .attr("method","post")
                    .submit();
                }

            }else{
                alert("비밀번호가 틀립니다.");
            }

        },
        error : function(err){
            console.log(err);
        }

    });

}

//비번 확인
function pwConfirm(){
   let mpw = document.getElementById('mpw').value;
   console.log(mpw);
   let mid = $('#mid').val();
   console.log(mid);
   if(mpw !== ''){
      $.ajax({
         type : 'post',
         url : '/pwConfirm',
         data : {
            mid : mid,
            mpw : mpw,
         },
         success : function(data){
            //비밀번호 일치 여부 확인
            console.log(data);
            if(data == 'true'){
               document.memberForm.action = '/member/del';
               document.memberForm.method = 'post';
               document.memberForm.submit();
            }else if(data === "false"){
               alert("비밀번호가 일치하지 않습니다.");
               return false;
            }
         },
         error : function(err){
            console.log(err);
         }
      })
   }
}

//삭제 비밀번호 팝업
function openDeletePopup(){
    $("#deletePopup").show();
}

function closeDeletePopup(){
    $("#deletePopup").hide();
}

//찜등록
function wishAction(){
   if(!mno){
       alert("로그인 후 이용해주세요.");
       location.href="/member/login";
       return;
   }
   
   $.ajax({
      type : "POST",
      url : "/wish/write",
      data : {
         ino : ino,
         mno : mno
      },
      success : function(data){
         console.log("data >> " + data);
         if(data === "1"){
            alert("찜 목록에 추가되었습니다.");
            location.href = "/item/one?ino=" + ino;
         } else if(data === "2"){
            alert("이미 찜한 상품입니다.");
         } else {
            alert("찜 등록 실패");
         }
      },
      error : function(err){
         console.log(err);
         alert("관리자에게 문의하세요.");
      }
   });
}

// 찜 취소 
function wishCancel(ino) {
    $.ajax({
        type : 'post',
        url : '/wish/cancel',
        data : { 
            'ino': ino 
        },
        success: function(data) {
            if (data === "LOGIN_RE") {
                alert("로그인이 필요한 서비스입니다.");
                location.href = "/member/login"; 
            } else if (data === "OK") {
                alert("찜이 취소되었습니다.");
                location.reload();
            } else {
                alert("처리 중 에러가 발생했습니다.");
            }
        }
    });
}

// 신고 팝업 열기
function openReportPopup() {
    $("#reportPopup").show();
}

// 신고 팝업 닫기
function closeReportPopup() {
    $("#reportPopup").hide();
    $("#reportId").val(""); 
}

function submitReport() {
    let inputId = $("#reportId").val();
    let sellerId = $("#sellerId").val();
    let targetMno = $("#targetMno").val();
    let currentIno = ino; // JSP 하단 스크립트에서 선언한 let ino = "${CURR.ino}";

    if (inputId !== sellerId) {
        alert("판매자 아이디가 일치하지 않습니다.");
        return;
    }

    if (confirm("정말 이 유저를 신고하시겠습니까?")) {
        let form = document.createElement("form");
        form.method = "POST";
        form.action = "/report/write";

        // 신고 대상자 번호
        let inputMno = document.createElement("input");
        inputMno.type = "hidden";
        inputMno.name = "mno";
        inputMno.value = targetMno;
        form.appendChild(inputMno);

        // 돌아올 상품 번호
        let inputIno = document.createElement("input");
        inputIno.type = "hidden";
        inputIno.name = "ino";
        inputIno.value = currentIno;
        form.appendChild(inputIno);

        document.body.appendChild(form);
        form.submit();
    }
}

function submitReport() {
    const inputId = $("#reportId").val();
    const sellerId = $("#sellerId").val();

    if (inputId !== sellerId) {
        alert("판매자 아이디가 일치하지 않습니다.");
        return;
    }

    if (confirm("정말 신고하시겠습니까?")) {
        $.post("/report/write", {
            mno: $("#targetMno").val(),
            ino: ino
        });
    }
}

function submitReportMyPage() {
    let inputId = $("#reportId").val(); 
    if (inputId === "") {
        alert("신고할 유저의 아이디를 입력해주세요.");
        return;
    }

    if (confirm(inputId + " 유저를 정말 신고하시겠습니까?")) {
        let form = document.createElement("form");
        form.method = "POST";
        form.action = "/report/write";

        let inputMid = document.createElement("input");
        inputMid.type = "hidden";
        inputMid.name = "mid"; 
        inputMid.value = inputId;

        form.appendChild(inputMid);
        document.body.appendChild(form);
        form.submit();
    }
}

//home.jsp에서 이름 클릭하면 창 계속 뜨게 하기 위함
// 유저 아바타 클릭 토글
const userAvatar = document.querySelector('.user-avatar');

if(userAvatar) {
    userAvatar.addEventListener('click', function(e) {
        e.stopPropagation();
        const userDropdown = document.querySelector('.user-dropdown');
        if(userDropdown) userDropdown.classList.toggle('active');
    });
}

// 바깥 클릭시 닫기
document.addEventListener('click', function() {
    const userDropdown = document.querySelector('.user-dropdown');
    if(userDropdown) userDropdown.classList.remove('active');
});

// 드롭다운 내부 링크 클릭 시 명시적으로 닫기
const userDropdown = document.querySelector('.user-dropdown');
if(userDropdown) {
    userDropdown.querySelectorAll('a').forEach(function(link) {
        link.addEventListener('click', function() {
            userDropdown.classList.remove('active');
        });
    });
}
