$(document).ready(function () {

    let idb = sessionStorage.getItem('idb')
    isiTable(0, 4,'');
    function isiTable(page, size,cari) {

        $.ajax({
           
            url: 'http://localhost:81/api/spesialisasiDokter/?page=' + page + '&size=' + size +'&cari='+cari,
            type: 'GET',
            success: function (data) {
                var txt = ''
                txt += '<table class="table table-info"><thead><tr>'
                txt += '<td>Nama</td><td>Diubah oleh</td><td>#</td>'
                txt += '</tr></thead>'
                txt += '<tbody>'
                for (i = 0; i < data.content.length; i++) {

                    txt += '<tr>'

                    txt += '<td>' + data.content[i].name + '</td>'
                    txt += '<td>' + '<input type="email" class="ubahol" >' + '</td>'
                   
                    txt += '<td> <input type="button" value="U"  name="' + data.content[i].id + '" class="SDEditBtn btn btn-primary">'
                    txt += ' <input type="button" value="H" name="' + data.content[i].id + '" class="SDDeleteBtn btn btn-danger"> </td>'
                    // txt +='<td><button type="button" value="U" name="' + data[i].id + '" class="hPasienEditBtn btn-primary"></button>'
                    // txt += '<button type="button" value="H" name="' + data[i].id + '" class="hPasienDeleteBtn btn-primary"></button></td>'
                    txt += '</tr>'


                }
                txt += '</tbody></table>'
                $('#spesialisasiDokterTable').html(txt)

                var tpages = data.totalPages
                if (tpages==0){ document.getElementById("errorPage").hidden = false;}
                else{document.getElementById("errorPage").hidden = true;}
                ptxt = ''
                ptxt += '<button class="btn info"> << </button>'
                for (p = 1; p <= tpages; p++) {
                    ptxt += ' <button class="btn info pagingBtn" value="' + p + '" > ' + p + ' </button> '
                  
                }
                ptxt += '<button class="btn info"> >> </button>'
                $('#tablePagination').html(ptxt)

                $('.pagingBtn').click(function () {
                    var page = $(this).val() - 1
                    var cr = sessionStorage.getItem('cari')
                    if (cr==null){cr=''}
                    isiTable(page, 4,cr)
                    
                })





                $('.SDEditBtn').click(function () {
                    editId = $(this).attr('name')
                    //sesion storage
                    sessionStorage.setItem('editIds', editId)
                    
                    bukaSDEdit()
                 

                })

                $('.SDDeleteBtn').click(function () {
                    editId = $(this).attr('name')
                    //sesion storage
                    sessionStorage.setItem('editIds', editId)
                    bukaSDDelete()
                })

            }

            

        })
        
      
        
    }
    
    function bukaSDEdit() {
        var editIds = sessionStorage.getItem('editIds')
        let idb = sessionStorage.getItem('idb')
      
        $.ajax({
            url: 'http://localhost/modalEditSD',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalSD").modal("show");
                $(".isiModalSD").html(data);
            }
        })

        $.ajax({
            url: 'http://localhost:81/api/spesialisasiDokter/byid/'+editIds,
            type: 'GET',
            success: function (data) {
                $('#EditModalSD').val(data.name)
                // $('#diubahOLeh').val(idb)
           
            }})

          
    }
    $("#SDEdtSimpanBtn").click(function () {
        var editIds = sessionStorage.getItem('editIds')
        var obj = {};
        obj.name =  $('#EditModalSD').val()
        var nama = $('#EditModalSD').val()
        obj.modifiedBy = idb
        var dJson = JSON.stringify(obj);
        // alert(editIds)
        if(nama==''){document.getElementById("errorEdtSD").hidden = false;}
        else{
            document.getElementById("errorEdtSD").hidden = true;
        $.ajax({
            url: "http://localhost:81/api/spesialisasiDokter/edt/" + editIds,
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
              // alert("edit success");
              // kembaliSupplier();
              $("#modalSD").modal("hide");
            //   location.reload();
            },
          });}

          $.ajax({
            url: 'http://localhost:81/api/biodata/byid/'+idb,
            type: 'GET',
            success: function (data) {
                $('.ubahol').eq(editId-1).val(data.fullname)
           
           
            }})
    })

    function bukaSDDelete() {
        var editIds = sessionStorage.getItem('editIds')

        $.ajax({
            url: 'http://localhost:80/modalHapusSD',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalSD").modal("show");
                $(".isiModalSD").html(data);
            }
        })

        $.ajax({
            url: 'http://localhost:81/api/spesialisasiDokter/byid/'+editIds,
            type: 'GET',
            success: function (data) {
                $('#HapusModalSD').html(data.name)
           
            }})

          
    }

    $('#SDDLTSimpanBtn').click(function () {
        var editIds = sessionStorage.getItem('editIds')
        $.ajax({
            url: 'http://localhost:81/api/spesialisasiDokter/dlt/' + editIds,
            type: 'DELETE',
            contentType: 'application/json',
            success: function (data) {
                $("#modalSD").modal("hide");
                location.reload();
                
            }
        })
    })







    $("#tambahSD").click(function () {
        $.ajax({
            url: "http://localhost:80/modalTambahSD",
            type: "GET",
            dataType: "html",
            success: function (data) {
                $("#modalSD").modal("show");
                $(".isiModalSD").html(data);
            },
        });
    });


    $('#SDAddSimpanBtn').click(function () {
        var obj = {}
        obj.name = $('#TambahModalSD').val()
        var nama = $('#TambahModalSD').val()
        obj.createdBy=idb
        var dJson = JSON.stringify(obj)
        if(nama ==''){document.getElementById("errorAddSD").hidden = false;}
        else{
            document.getElementById("errorAddSD").hidden = true;
        $.ajax({
            url: 'http://localhost:81/api/spesialisasiDokter/add',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                $("#modalSD").modal("hide");
                location.reload()
            }
        })}
    })

    $('#inputHubunganSpesialisasi').eq(0).keypress(function (e) {
        var key = e.which;
        if (key == 13)  // the enter key code
        {
            sessionStorage.setItem('cari', $(this).val())
            var cari = $(this).val()
            isiTable(0,4,cari)
            
           
        }
    });

    $('#SDDLTBatal, #SDEdtBatal, #SDAddBatal').click(function () {
        $.ajax({
            url: 'http://localhost:80/spesialisasidokter/',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalSD").modal("hide");
              location.reload()
            }
        })
    })
});