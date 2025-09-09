$(document).ready(function () {

    let idb = sessionStorage.getItem('idb')

    isiTable('');
    function isiTable(cari) {

        $.ajax({
            // url: 'http://localhost:81/api/customerRelation/getAllrPasien/',
            url: 'http://localhost:81/api/customerRelation/?cari='+cari,
            type: 'GET',
            success: function (data) {
                var txt = ''
                txt += '<table class="table table-info"><thead><tr>'
                txt += '<td>Nama</td><td>#</td>'
                txt += '</tr></thead>'
                txt += '<tbody>'
                for (i = 0; i < data.length; i++) {

                    txt += '<tr>'

                    txt += '<td>' + data[i].name + '</td>'
                    txt += '<td> <input type="button" value="U"  name="' + data[i].id + '" class="hPasienEditBtn btn btn-primary ">'
                    txt += ' <input type="button" value="H" name="' + data[i].id + '" class="hPasienDeleteBtn btn btn-danger"> </td>'
                    // txt +='<td><button type="button" value="U" name="' + data[i].id + '" class="hPasienEditBtn btn-primary"></button>'
                    // txt += '<button type="button" value="H" name="' + data[i].id + '" class="hPasienDeleteBtn btn-primary"></button></td>'
                    txt += '</tr>'


                }
                txt += '</tbody></table>'
                $('#hubunganPasienTable').html(txt)

                $('.hPasienEditBtn').click(function () {
                    editId = $(this).attr('name')
                    //sesion storage
                    sessionStorage.setItem('editIds', editId)
                
                    bukaHPEdit()
                 

                })

                $('.hPasienDeleteBtn').click(function () {
                    editId = $(this).attr('name')
                    //sesion storage
                    sessionStorage.setItem('editIds', editId)
                    bukaHPDelete()
                })

            }
        })
    }

    function bukaHPEdit() {
        var editIds = sessionStorage.getItem('editIds')
   
        $.ajax({
            url: 'http://localhost:80/modalEditHubPas',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalHPasien").modal("show");
                $(".isiModalHPasien").html(data);
            }
        })

        $.ajax({
            url: 'http://localhost:81/api/customerRelation/byid/'+editIds,
            type: 'GET',
            success: function (data) {
                $('#EditModalHP').val(data.name)
           
            }})
    }
    $("#HPEdtSimpanBtn").click(function () {
        var editIds = sessionStorage.getItem('editIds')
        var obj = {};
        obj.name =  $('#EditModalHP').val()
        var nama = $('#EditModalHP').val()
        obj.modifiedBy = idb
        var dJson = JSON.stringify(obj);
        // alert(editIds)

        if(nama==''){document.getElementById("errorEdtHP").hidden = false;}
        else{
            document.getElementById("errorEdtHP").hidden = true;
        $.ajax({
            url: "http://localhost:81/api/customerRelation/edt/" + editIds,
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
              // alert("edit success");
              // kembaliSupplier();
              $("#modalHPasien").modal("hide");
              location.reload();
            },
          });}
    })

    function bukaHPDelete() {
        var editIds = sessionStorage.getItem('editIds')

        $.ajax({
            url: 'http://localhost:80/modalHapusHubPas',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalHPasien").modal("show");
                $(".isiModalHPasien").html(data);
            }
        })

        $.ajax({
            url: 'http://localhost:81/api/customerRelation/byid/'+editIds,
            type: 'GET',
            success: function (data) {
                $('#HapusModalHP').html(data.name)
           
            }})
    }

    $('#HPDLTSimpanBtn').click(function () {
        var editIds = sessionStorage.getItem('editIds')
        $.ajax({
            url: 'http://localhost:81/api/customerRelation/dlt/' + editIds,
            type: 'DELETE',
            contentType: 'application/json',
            success: function (data) {
                $("#modalHPasien").modal("hide");
                location.reload();
                
            }
        })
    })







    $("#tambahHubP").click(function () {
        $.ajax({
            url: "http://localhost:80/modalTambahHubPas",
            type: "GET",
            dataType: "html",
            success: function (data) {
                $("#modalHPasien").modal("show");
                $(".isiModalHPasien").html(data);
            },
        });


    });


    $('#HPAddSimpanBtn').click(function () {
        var obj = {}
        obj.name = $('#TambahModalHP').val()
        var nama = $('#TambahModalHP').val()
        obj.createdBy =idb;
        var dJson = JSON.stringify(obj)
        if(nama==""){document.getElementById("errorAddHP").hidden = false;}
        else{
            document.getElementById("errorAddHP").hidden = true;
        $.ajax({
            url: 'http://localhost:81/api/customerRelation/add',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                $("#modalHPasien").modal("hide");
                location.reload()
            }
        })}
    })


    $('#inputHubunganPasien').eq(0).keypress(function (e) {
        var key = e.which;
        if (key == 13)  // the enter key code
        {
            sessionStorage.setItem('cari', $(this).val())
            var cari = $(this).val()
            isiTable(cari)
        }
    });


    $('#HPDLTBatal, #HPEdtBatal, #HPAddBatal').click(function () {
        $.ajax({
            url: 'http://localhost:80/hubunganpasien/',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalHPasien").modal("hide");
              location.reload()
            }
        })
    })

});