$(document).ready(function  (){

  $.ajax({
    url: 'http://localhost:81/api/biodata/',
    type: 'GET',
    success: function (data) {
      var biolength = data[data.length-1].id;
      sessionStorage.setItem('biolength', biolength)
      }})
      var biolength = sessionStorage.getItem('biolength')

      // alert(biolength);

        

  isiTable('');
    function isiTable(cari) {

    $.ajax({
        url: 'http://localhost:81/api/biodata/pasien/?cari=' + cari,
        type: 'GET',
        success: function (data) {
            
            var txt = ''
            txt += '<table class="table table-info"><thead><tr>'
            // txt += '<td>Nama</td><td>Umur</td><td>Jumlah Chat</td><td>Jumlah Janji</td><td>Action</td>'
            txt += '</tr></thead>'
            txt += '<tbody>'
            for (i = 0; i < data.length; i++) {
                
                txt += '<tr>'
                txt +='<td><div class="form-check"><input class="form-check-input" type="checkbox" value="" id="flexCheckDefault"><label class="form-check-label" for="flexCheckDefault"></label>'
                txt +=  data[i].fullname + '</br>'+data[i].umur+' Tahun</br>'+data[i].jumlah_chat+' Chat Online, '+data[i].jumlah_janji+' Janji Dokter</td>'
                // txt += '<td> <input type="button" value="Ubah" name="'+ data[i].id +'" class="pasienEditBtn"> '
                // txt += ' <input type="button" value="Hapus" name="'+ data[i].id +'" class="supplierDeleteBtn"></label></br></br></br></div> </td>'
                txt +='<td>  <a href="#" class="pasienEditBbtn text-primary" name="'+ data[i].id +'" ><i class="material-icons">edit</i>Edit</a>'
                txt +='<a href="#" class="pasienDltBtn text-primary" name="'+ data[i].id +'" ><i class="material-icons">delete</i>Hapus</a></label></br></br></br></div> </td>'
                txt += '</tr>'
                
            }
            txt += '</tbody></table>'
            $('#pasienTable').html(txt)


            

            
            $('.pasienEditBbtn').click(function(){
                editId = $(this).attr('name')
                //sesion storage
                sessionStorage.setItem('editIds',editId)
                bukaPasienEdit()
            })

            $('.supplierDeleteBtn').click(function(){
                editId = $(this).attr('name')
                //sesion storage
                sessionStorage.setItem('editIds',editId)
                bukaSupplierDelete()
            })

        }
        
    })
}
function bukaPasienEdit() {
  var editIds = sessionStorage.getItem('editIds')

  $.ajax({
      url: 'http://localhost/modalEditPas',
      type: 'GET',
      dataType: 'html',
      success: function (data) {
          $("#modalPasien").modal("show");
          $(".isiModalPasien").html(data);
      }
  })
  $.ajax({
    url: 'http://localhost:81/api/biodata/byid/'+editIds,
    type: 'GET',
    success: function (data) {
        $('.inputpasienEDT').eq(0).val(data.fullname)
   
    }})

}


$("#PasienAdd").click(function () {
  $.ajax({
    url: "http://localhost:80/modalTambahPas",
    type: "GET",
    dataType: "html",
    success: function (data) {
      $("#modalPasien").modal("show");
      $(".isiModalPasien").html(data);
    },
  });
});

// $('#pasienTmbhBtn').click(function () {
//   var obj = {}
//   // obj.biodataId = 13;
//   obj.rhesusType="POSI";
//   // obj.dob = $('.inputpasien').eq(1).val()
//   // obj.gender = $('.inputpasien').eq(0).val()
//   // if($('.inputpasien').eq(2).prop("checked",true)){
//   //   obj.gender = "P";
//   // }
//   // if($('.inputpasien').eq(3).prop("checked",true)){
//   //   obj.gender = "L";
//   // }

//   // if($('.inputpasien').eq(4).prop("checked",true)){
//   //   obj.rhesus_type = "POSI";
//   // }
//   // if($('.inputpasien').eq(5).prop("checked",true)){
//   //   obj.rhesus_type = "NEGA";
//   // }
//   var dJson = JSON.stringify(obj)
//   $.ajax({
//       url: 'http://localhost:81/api/customer/addPasiencus',
//       type: 'POST',
//       contentType: 'application/json',
//       data: dJson,
//       success: function (data) {
//           $("#modalPasien").modal("hide");
//           // location.reload()
//       }
//   })
//   })

$('#pasienTmbhBtn').click(function () {
  var obj = {}
  obj.fullname = $('.inputpasien').eq(0).val()
  var dJson = JSON.stringify(obj)
  $.ajax({
      url: 'http://localhost:81/api/biodata/addPasienbio',
      type: 'POST',
      contentType: 'application/json',
      data: dJson,
      success: function (data) {
          $("#modalPasien").modal("hide");
          location.reload()
      }
  })
})

$('#pasienTambahBatal').click(function () {
  $.ajax({
      url: 'http://localhost:80/pspasien/',
      type: 'GET',
      dataType: 'html',
      success: function (data) {
        $("#modalPasien").modal("hide");
      }
  })
})

// $('#dsss').eq(0).keypress(function (e) {
//   var key = e.which;
//   if (key == 13)  // the enter key code
//   {
//       sessionStorage.setItem('cari', $(this).val())
//       var cari = $(this).val()
//       isiTable(cari)
//   }
// });


$('#searchPasien').click(function () {
  
      sessionStorage.setItem('cari', $('#dsss').val())
      var cari = $('#dsss').val()
      isiTable(cari)
  
});

$("#hapusPasien").click(function () {
  $.ajax({
    url: "http://localhost:80/modalHapusPas",
    type: "GET",
    dataType: "html",
    success: function (data) {
      $("#modalPasien").modal("show");
      $(".isiModalPasien").html(data);
    },
  });
});

});
