$(document).ready(function () {
  let idb = sessionStorage.getItem('idb')

  ///display semua profil pojo
  $.ajax({
    url: "http://localhost:81/api/profil/byid/" + idb,
    type: "GET",

    success: function (data) {
      $(".input").eq(0).val(data.fullname);
      $(".input").eq(2).val(data.mobile_phone);
      $(".input2").eq(0).val(data.fullname);
      $(".input2").eq(2).val(data.mobile_phone);
      $(".input").eq(1).val(data.dob);
      $(".input2").eq(1).val(data.dob);
      $(".input").eq(3).val(data.email);
      $(".input3").eq(0).val(data.email);
      $(".input").eq(4).val(data.password);
      // $(".input4").eq(0).val(data.password);
    },
  });

  // tombol tampilin modal edit data pribadi
  $("#dPribadi").click(function () {
    $.ajax({
      url: "http://localhost:80/listpedit",
      type: "GET",
      dataType: "html",
      success: function (data) {
        $("#modalProfil").modal("show");
        $(".isiModal").html(data);
      },
    });
  });

  //tombol tampilin modal edit email
  $("#dEmail").click(function () {
    $.ajax({
      url: "http://localhost:80/listemailedit",
      type: "GET",
      dataType: "html",
      success: function (data) {
        $("#modalProfil").modal("show");
        $(".isiModal").html(data);
      },
    });
  });

  // tomboll tampilin modal  edit pass
  $("#dPass").click(function () {
    $.ajax({
      url: "http://localhost:80/listpassedit",
      type: "GET",
      dataType: "html",
      success: function (data) {
        $("#modalProfil").modal("show");
        $(".isiModal").html(data);
      },
    });
  });

  // edit profil fullname dan mobilephone,dob untuk dirubah
  $("#profilEdtBtn").click(function () {
    var obj = {};
    obj.fullname = $(".input2").eq(0).val();
    obj.mobilePhone = $(".input2").eq(2).val();
    var dJson = JSON.stringify(obj);
    var nama = $(".input2").eq(0).val();
    var nohp = $(".input2").eq(2).val();
        ///edit nama dob no.hp
        obj.dob = $(".input2").eq(1).val();
        var dJson = JSON.stringify(obj);
        var tanggal = $(".input2").eq(1).val();
        let currentDate = new Date().toJSON().slice(0, 10);
    
   
    if (nama == '' || nohp == ''|| tanggal=='') {
      // alert("nama, tanggal lahir, dan no.Hp harus diisi")
      document.getElementById("errorProfil").hidden = false;
    }

    else if(nohp.length<11||isNaN(nohp)){
      // alert("no hp kurang dari 12 karakter/bukan angka ")
      document.getElementById("errorProfil2").hidden = false;
    }

    else if(tanggal>currentDate){document.getElementById("errorProfil3").hidden = false;}

    else {

      $.ajax({
        url: "http://localhost:81/api/biodata/edt/" + idb,
        type: "PUT",
        contentType: "application/json",
        data: dJson,
        success: function (data) {
          // alert("edit success");
          // kembaliSupplier();
          // $("#modalProfil").modal("hide");
          // location.reload();
        },
      });

      $.ajax({
        url: "http://localhost:81/api/customer/edt/" + idb,
        type: "PUT",
        contentType: "application/json",
        data: dJson,
        success: function (data) {
      
          $("#modalProfil").modal("hide");
          location.reload();
        },
      });
    }


    
   
 
    
    }

  );

  //edit dan notifikasi email simpan berhasil
  $("#profilAkunEdtBtn").click(function () {
    var obj = {};
    obj.email = $(".input3").eq(0).val();
    obj.password = $(".input").eq(4).val();
    var dJson = JSON.stringify(obj);
    var mail = $(".input3").eq(0).val();
    var validRegex = /^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$/;
    if (mail == '') {
      // alert("email harus diisi")
      document.getElementById("errorMail").hidden = false;

    }
    else if(!mail.match(validRegex)){
      document.getElementById("errorMail2").hidden = false;
    }

    else {

      $.ajax({
        url: "http://localhost:81/api/user/edt/" + idb,
        type: "PUT",
        contentType: "application/json",
        data: dJson,
        success: function (data) {
          // alert("edit success");
          // kembaliSupplier();
          // $("#modalProfil").modal("hide");
          // location.reload();
        },
      });
      //
      $.ajax({
        url: "http://localhost:80/profilNotifSimpanEmail",
        type: "GET",
        dataType: "html",
        success: function (data) {
          // $("#isiContent").html(data);
          $("#modalProfil").modal("show");
          $(".isiModal").html(data);
        },
      });
    }
  });

  //edit dan notifikasi password simpan berhasil
  $("#profilPassEdtBtn").click(function () {
    var obj = {};
    obj.password = $(".input4").eq(0).val();
    obj.email = $(".input").eq(3).val();
    var dJson = JSON.stringify(obj);
    var pass = $(".input4").eq(0).val();
    var passUl = $(".input4").eq(1).val();
    // const passwordRegex = /^(?=.[a-z])(?=.[A-Z])(?=.\d)(?=.[@#$%^&+=!]).{8,}$/gm;
    const passwordRegex =  /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()\-+.]).{6,20}$/;
    if (pass == '') {
      // alert("password tidak boleh kosong")
      document.getElementById("errorPass3").hidden = false;
      document.getElementById("errorPass2").hidden = true;
    }
    else if (pass.trim().length < 8) {
      // alert("password tidak boleh kurang dari 8 karakter")
      document.getElementById("errorPass2").hidden = false;
      document.getElementById("errorPass3").hidden = true;
    }

    else if (pass != passUl) {
      // alert("password tidak sama")
      document.getElementById("errorPass").hidden = false;
      document.getElementById("errorPas2").hidden = true;
      document.getElementById("errorPas3").hidden = true;
    }
    else if(passwordRegex.test(pass)==false){
      document.getElementById("errorPass4").hidden = false;
    }
    else {
      $.ajax({
        url: "http://localhost:81/api/user/edt/" + idb,
        type: "PUT",
        contentType: "application/json",
        data: dJson,
        success: function (data) {
          // alert("edit success");
          // kembaliSupplier();
          // $("#modalProfil").modal("hide");
          // location.reload();
        },
      });
      //////
      $.ajax({
        url: "http://localhost:80/profilNotifSimpanPass",
        type: "GET",
        dataType: "html",
        success: function (data) {
          // $("#isiContent").html(data);
          $("#modalProfil").modal("show");
          $(".isiModal").html(data);
        },
      });
    }
  });


  $("#pasienSL").click(function () {
    $.ajax({
      url: "http://localhost:80/pspasien",
      type: "GET",
      dataType: "html",
      success: function (data) {
        $("#isiPasien").html(data);
      },
    });
  });

  
  // fungsi photo profil 
  bukaFotoProfil()
  function bukaFotoProfil() {
    let idb = sessionStorage.getItem('idb')
    $.ajax({
      url: "http://localhost:81/api/biodata/byid/" + idb,
      type: "GET",
      success: function (data) {
        var since = data.createdOn.substring(0,4)
        $('#member').html("Member Since "+since)
        if (data.image == null || data.image == '') {
          $('#fotoprofil').attr('src', '/img/default-profile-pic.jpg');
        } else{
          var image = 'http://localhost:81/api/biodata/getimg/' + idb
          $('#fotoprofil').attr('src', image)
        }
      },
    })
  }

  // Modal Ganti Images Profil
  $('#editImg').click(function () {
    $.ajax({
      url: "http://localhost:80/editImg",
      type: "GET",
      dataType: "html",
      success: function (data) {
        $("#modalProfil").modal("show");
        $('.idModalTitle').html('Ganti Foto Profil')
        $(".isiModal").html(data);
      }
    });
  })

  $('#saveImgBtn').click(function () {
    validasiImage()
  })

  function validasiImage() {
    let idb = sessionStorage.getItem('idb')
    var rename = $('#filename').val()
    var inputFile = document.getElementById('fileInput');
    // var filename = inputFile.files[0].name
    var pathFile = inputFile.value;
    var ekstensiOk = /(\.jpg|\.jpeg|\.png|\.gif)$/i;
    var files = document.getElementById('fileInput').files[0];
    // console.log(files.size)
    if (pathFile == null || pathFile == '') {
      var mError = '<p style="color: red; font-style: italic; font-size:small;">*Anda belum memilih file</p>'
      $('#messageError').html(mError)
    } else if (!ekstensiOk.exec(pathFile)) {
      var mError = '<p style="color: red; font-style: italic; font-size:small;">*Silakan upload file dengan ekstensi .jpeg/.jpg/.png/.gif</p>'
      $('#messageError').html(mError)
      inputFile.value = '';
      return false;
    } else if (files.size > 1000000) {
      var mError = '<p style="color: red; font-style: italic; font-size:small;">*File lebih besar dari 1 MB</p>'
      $('#messageError').html(mError)
      inputFile.value = '';
    } else {
      $.ajax({
        url: "http://localhost:80/previewimg",
        type: "GET",
        dataType: "html",
        success: function (data) {
          $("#modalProfil").modal("show");
          $('.idModalTitle').html('Preview Foto Profil')
          $(".isiModal").html(data);
          var image = 'http://localhost:81/api/biodata/getimg/' + idb
          $('#fotobefore').attr('src', image)
          if (files) {
            let reader = new FileReader();
            reader.onload = function (e) {
              console.log(e.target.result)
              $('#fotoafter').attr('src', e.target.result)
            }
            reader.readAsDataURL(files)
          }
          $('#confirmImg').click(function () {
            console.log(rename)
            var form = new FormData();
            if (rename == '') {
              form.append("file", files)
            }else{
              form.append("file", files, rename);
            }
            $.ajax({
              url: 'http://localhost:81/api/biodata/edtimg/' + idb,
              type: 'PUT',
              processData: false,
              mimeType: 'multipart/form-data',
              contentType: false,
              data: form,
              success: function (data) {
                alert("upload success")
                $("#modalProfil").modal("hide")
                location.reload()
              }
            })
          })
        }
      });
    }
  }
  

  $('#confirmbatal').click(function () {
    $("#modalProfil").modal("hide")
  })


  $('#profilAkunEdtBatal, #profilPassEdtBatal, #profilEdtBatal').click(function () {
    $.ajax({
        url: 'http://localhost:80/psl/',
        type: 'GET',
        dataType: 'html',
        success: function (data) {
          $("#modalProfil").modal("hide");
        }
    })
  })

});
