$(document).ready(function () {


    // Untuk Mengisi Table RoleId
    isiTableRole(0, 2, '')
    function isiTableRole(page, size, cari) {

        $.ajax({
            url: 'http://localhost:81/api/hakAkses/hak/?page=' + page + '&size=' + size + '&cari=' + cari,
            type: 'GET',
            success: function (data) {
                var txt = ''
                txt += '<table class="table"><thead><tr>'
                txt += '<th>Nama</th><th>Kode</th><th>Diubah oleh</th><th>#</th>'
                txt += '</tr></thead><tbody>'
                // console.log(data)
                for (let i = 0; i < data.content.length; i++) {
                    txt += '<tr>'
                    txt += '<td>' + data.content[i].name + '</td>'
                    txt += '<td>' + data.content[i].code + '</td>'
                    if (data.content[i].fullname == null) {
                        txt += '<td><span class="ubahOleh"></span><td>'
                    }else{
                        txt += '<td><span class="ubahOleh">' + data.content[i].fullname + '</span><td>'
                    }
                    // txt += '<td><input type="text" class="ubahOleh" value="" ><td>'
                    txt += '<td><button class="modalUbah btn btn-warning" value="U" name= "' + data.content[i].id + '"> U </button>'
                    txt += ' | '
                    txt += '<button class="modalHapus btn btn-danger" value="H" name= "' + data.content[i].id + '"> H </button></td>'
                    txt += '</tr>'
                }
                txt += '</tbody></table>'
                $('#hakakses').html(txt)

                var tpages = data.totalPages
                ptxt = ''
                if (data.totalElements != 0) {
                    ptxt += '<button class="btn info"> << </button>'
                    for (p = 1; p <= tpages; p++) {
                        if (p == page + 1) {
                            ptxt += ' <button class="btn info pagingBtn active" value="' + p + '" > ' + p + ' </button> ';
                        } else {
                            ptxt += ' <button class="btn info pagingBtn" value="' + p + '" > ' + p + ' </button> ';
                        }
                    }
                    ptxt += '<button class="btn info"> >> </button>'
                } else if (data.totalElements == 0) {
                    ptxt += '<b> Not Found </b>'
                }
                $('#page').html(ptxt)

                $('.pagingBtn').click(function () {
                    var page = $(this).val() - 1
                    var cr = sessionStorage.getItem('cari')
                    if (cr == null) { cr = '' }
                    isiTableRole(page, 2, cr)
                })

                // Show Modal Ubah
                $('.modalUbah').click(function () {
                    // Mengambil id
                    editId = $(this).attr('name')
                    sessionStorage.setItem('editIds', editId)
                    $('#modalUbahRole').modal("show")
                    // untuk mengisi input 
                    isiEdit()
                })

                // Show Modal hapus
                $('.modalHapus').click(function () {
                    // Mengambil id
                    editId = $(this).attr('name')
                    sessionStorage.setItem('dlttIds', editId)
                    $('#modalHapusRole').modal("show")
                    // untuk mengisi input 
                    isiHapus()
                })

            }


        })
    };

    // Untuk Mmengisi Kolom pada modal Ubah
    function isiEdit() {
        var editIds = sessionStorage.getItem('editIds')
        $.ajax({

            url: 'http://localhost:81/api/hakAkses/byid/' + editIds,
            type: 'GET',
            success: function (data) {
                $('#RoleUbahname').val(data.name)
                $('#RoleUbahkode').val(data.code)

            }
        })
    }

    // Untuk Mmengisi Kolom pada modal hapus
    function isiHapus() {
        var dltId = sessionStorage.getItem('dlttIds')
        $.ajax({

            url: 'http://localhost:81/api/hakAkses/byid/' + dltId,
            type: 'GET',
            success: function (data) {
                $('#RoleHapusname').html(data.name)
            }
        })
    }

    // Untuk Button Cari
    $('#inputcari').eq(0).keypress(function (e) {
        var key = e.which;
        if (key == 13)  // the enter key code
        {
            sessionStorage.setItem('cari', $(this).val())
            var cari = $(this).val()
            isiTableRole(0, 2, cari)
        }
    });

    $('#btnTambah').click(function () {
        $("#modalTambahRole").modal("show");
    })

    // Button Simpan Pada Tambah Role
    $('#btntambahSimpan').click(function () {
        var obj = {}
        obj.name = $('#Rolename').val()
        obj.code = $('#Rolekode').val()
        obj.createdBy = sessionStorage.getItem('editId')
        // console.log(obj.createdBy)
        var dJson = JSON.stringify(obj)

        $.ajax({
            url: 'http://localhost:81/api/hakAkses/add',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
            // console.log(data.result)
                if (obj.name == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Name Tidak Boleh Kosong</p>'
                    $('#isitambahRole').html(mandatori)
                    $('#isitambahRole2').html('')
                } else if (obj.code == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Code Tidak boleh kosong</p>'
                    $('#isitambahRole').html('')
                    $('#isitambahRole2').html(mandatori)
                }else if (data.result == 'Data tidak boleh kemabar') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Data tidak boleh kemabar</p>'
                    $('#isitambahRole').html(mandatori)
                    $('#isitambahRole2').html(mandatori)
                }else{
                $("#modalTambahRole").modal("hide");
                $('#isitambahRole2').html('')
                $('#isitambahRole').html('')
                // location.reload()
                }
            }
        });
    })

    // Button Simpan Pada Ubah Role
    $('#btnSimpanUbah').click(function () {
        var editIds = sessionStorage.getItem('editIds')
        var editIdByRole = sessionStorage.getItem('idr')
        var obj = {}
        obj.name = $('#RoleUbahname').val()
        obj.code = $('#RoleUbahkode').val()
        obj.modifiedBy = editIdByRole
        var dJson = JSON.stringify(obj)
        // alert(editId)
        $.ajax({
            url: "http://localhost:81/api/hakAkses/edit/" + editIds,
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
                if (obj.name == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Name Tidak Boleh Kosong</p>'
                    $('#isiubahRole').html(mandatori)
                    $('#isiubahRole2').html('')
                }else if (obj.code == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Code Tidak boleh kosong</p>'
                    $('#isiubahRole').html('')
                    $('#isiubahRole2').html(mandatori)
                }else if (data.result == 'Data tidak boleh kemabar') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Data tidak boleh kemabar</p>'
                    $('#isiubahRole').html(mandatori)
                    $('#isiubahRole2').html(mandatori)
                    alert(data.result)
                }else{
                    $("#modalUbahRole").modal("hide");
                    $('#isiubahRole2').html('')
                    $('#isiubahRole').html('')
                    // location.reload();
                }
            }
        })
    })

    // Button Delete Pada Hapus Role
    $('#btnSimpanHapus').click(function () {
        var dltId = sessionStorage.getItem('dlttId')
        var dltIdByRole = sessionStorage.getItem('idr')
        var obj = {}
        obj.delete = dltIdByRole
        console.log(obj.delete)
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: 'http://localhost:81/api/hakAkses/dlt/' + dltId + '/' + dltIdByRole,
            type: 'DELETE',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                $("#modalHapusRole").modal("hide");
                // location.reload();
            }
        })
    })


    $('#btntambahBatal, #btnBatalUbah, #btnBatalHapus').click(function () {
        $.ajax({
            url: 'http://localhost:80/hak',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $("#modalHapusRole").modal("hide");
                $("#modalUbahRole").modal("hide");
                $("#modalTambahRole").modal("hide");
                location.reload()
            }
        })
    })



});