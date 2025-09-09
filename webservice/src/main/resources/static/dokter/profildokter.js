$(document).ready(function(){

    isiProfilDokter()

    function isiProfilDokter(){
        var id = sessionStorage.getItem('idb')
        $.ajax({
            url: 'http://localhost:81/api/caridokter/profil/'+id,
            type: 'GET',
            success: function (data) {
                
                var idb = sessionStorage.getItem('idb')
                var namaDokter = '<p class="text-primary text-center">'+data.fullname+'</p>'

                if(data.specialization == null){
                    var spesialisasi= '<p class="text-center"> Belum menambahkan spesialisasi</p>'
                }else{
                    var spesialisasi= '<p class="text-center"> Spesialis '+data.specialization+'</p>'
                }

                var idDoctor = data.doctor_id

                sessionStorage.setItem('sesId', idDoctor)
                
                $('.namaDokter').html(namaDokter)
                $('.spesialisasi').html(spesialisasi)
                
                if (data.image == null || data.image == '') {
                    $('.imagePath').html('<img src="'+data.image_path+'" class="card-img-top rounded-circle align-self-center mt-3" alt="foto-profil" style="height: 150px;width: 150px;">')
                } else {
                    var img = 'http://localhost:81/api/biodata/getimg/' + idb
                    $('.imagePath').html('<img src="'+ img +'" class="card-img-top rounded-circle align-self-center mt-3" alt="foto-profil" style="height: 150px;width: 150px;">')
                    
                }
                
                isiKonsultasiChat()
                isiJanji()
                isiTindakanDokter()
                isiRiwayatPraktekDokter()
                isiPendidikanDokter()
            }
            
        })
        
    }
    function isiKonsultasiChat(){
        var idDoc = sessionStorage.getItem('sesId')
        $.ajax({
            url: 'http://localhost:81/api/chatcustomer/'+idDoc,
            type: 'GET',
            success: function (data) {
                var isiChat = ''
                if(data.chat == null || data.chat == 0){
                    isiChat = ''
                }else {
                    isiChat = '<span class="badge bg-secondary rounded-circle">'+data.chat+'</span>'
                }
                $('#chat').html(isiChat)
            }
        })
    }

    function isiJanji(){
        var id = sessionStorage.getItem('sesId')
        $.ajax({
            url: 'http://localhost:81/api/appointment/'+id,
            type: 'GET',
            success: function (data) {
                var isiJanji = ''
                if(data.janji == null || data.janji == 0){
                    isiJanji= ''
                }else {
                    isiJanji = '<span class="badge bg-secondary rounded-circle">'+data.janji+'</span>'
                }
                $('#janji').html(isiJanji)
            }
        })
    }

    // isiTindakanDokter()
    function isiTindakanDokter(){
        var id = sessionStorage.getItem('sesId')
        $.ajax({
            url: 'http://localhost:81/api/doctortreatment/'+id,
            type: 'GET',
            success: function (data) {
                var tindakan = ''
                for (i = 0; i < data.length; i++){
                    tindakan += '<li class="text-muted" style="font-size: 14px;">'+data[i].name+'</li>'
                    
                }
                $('.tindakan').html(tindakan)
                
                

            }
        })
    }

    // isiRiwayatPraktekDokter()
    function isiRiwayatPraktekDokter(){
        var id = sessionStorage.getItem('sesId')
        $.ajax({
            url: 'http://localhost:81/api/caridokter/praktek/'+id,
            type: 'GET',
            success: function (data) {
                var riwayatPraktek = ''
                for (i = 0; i < data.length; i++){
                    var startDate = data[i].start_date
                    var outStart = startDate.substr(0,4)

                    var endDate = data[i].end_date.substr(0,10)
                    var currenDate = new Date().toISOString().substring(0,10)
                    console.log(currenDate);
            
                    var outEnd = ''
                    if(endDate == currenDate){
                        outEnd = 'Sekarang'
                    }else {
                        outEnd = endDate.substr(0,4)
                    }

                    riwayatPraktek += '<li class="text-muted" style="font-size: 16px;">'+ data[i].name +'<ul><li class="text-muted ms-2" style="font-size: 14px">'+data[i].specialization+'<span class="ms-5" style="font-size: 14px;">'+outStart+' - '+outEnd+'</span></li></ul></li>'

                }
                $('.riwayatPraktek').html(riwayatPraktek)
                
                

            }
        })
    }

    // isiPendidikanDokter()
    function isiPendidikanDokter(){
        var id = sessionStorage.getItem('sesId')
        $.ajax({
            url: 'http://localhost:81/api/caridokter/pendidikan/'+id,
            type: 'GET',
            success: function (data) {
                var pendidikan = ''
                for (i = 0; i < data.length; i++){
                    pendidikan += '<li class="text-muted" style="font-size: 16px;">'+ data[i].institution_name +'<ul><li class="text-muted ms-2" style="font-size: 14px">'+data[i].major+'<span class="ms-5" style="font-size: 14px;">'+data[i].end_year+'</span></li></ul></li>'
                    
                }
                $('.pendidikan').html(pendidikan)
                

            }
        })
    }

    // ------------------ Ubah Image -------------------
    $('#editImg').click(function(){
        idBio = sessionStorage.getItem('idb')
        $.ajax({
            url: 'http://localhost:80/ubahimagedokter',
            type: 'GET',
            dataType: 'html',
            success: function (data) {
                $('#titleImg').html('Ubah Foto Profil')
                $('.imgDokter').html(data)
                $('#idbio').val(idBio)
                $('#modalImgDokter').modal('show')
            }
        })
    })

    $('.btn-close').click(function(){
        $('#modalImgDokter').modal('hide')
    })

    $('#saveImgBtn').click(function(){
        validasiImage()
    })
    
    function validasiImage() {
        var inputFile = document.getElementById('fileInput');
        var pathFile = inputFile.value;
        var ekstensiOk = /(\.jpg|\.jpeg|\.png|\.gif)$/i;
        let idb = sessionStorage.getItem('idb')
        let files = document.getElementById('fileInput').files[0];
        // console.log(files.size)
        var form = new FormData();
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
            form.append("file", fileInput.files[0]);
            $.ajax({
                url: 'http://localhost:81/api/biodata/edtimg/' + idb,
                type: 'PUT',
                processData: false,
                mimeType: 'multipart/form-data',
                contentType: false,
                data: form,
                success: function (data) {
                alert("upload success")
                $("#modalImgDokter").modal("hide")
                location.reload()
                }
            })
        }
    }
    
    // -------------------------------------------------


    // --------------- Tambah Tindakan ---------------------
    function isiContentTindakanDokter(){
        var id = sessionStorage.getItem('sesId')
        $.ajax({
            url: 'http://localhost:81/api/doctortreatment/'+id,
            type: 'GET',
            success: function (data) {
                var tindakan = ''
                if(data.length == 0){
                    tindakan += '<h3 class="text-primary" >Anda belum menambahkan Tindakan</h3>'
                }else {
                    for (i = 0; i < data.length; i++){
                        tindakan += '<button type="button" class="btn btn-info mx-2 my-1 rounded-pill deleteTindakan" name="'+data[i].id_tindakan+'" >'+data[i].name+'<span class="badge ms-2 text-black fw-bold" >X</span></button>' 
                    }
                }
                
                $('.content-profil').html(tindakan)

                var buttonTambah = ''
                buttonTambah += '<button class="btn btn-primary btn-lg" id="addTindakan" style="border-radius: 50%;"><i class="fa fa-plus"></i></button>'
                $('#button-tambah').html(buttonTambah)

                $('#addTindakan').click(function(){
        
                    $('#modalAddTindakan').modal('show')
                    $('#inputAddTindakan').val('')

                })

                $('.deleteTindakan').click(function(){
                    
                    var idTindakan = $(this).attr('name')
                    sessionStorage.setItem('idTdk', idTindakan)
                    bukaDelTindakan()
                    
                })

            }
        })
        isiTindakanDokter()
    }

    $('.klikTindakan').click(function(){
        // $(this).parent('li.a').addClass( 'active' );
        isiContentTindakanDokter()
    })

    

    $('#batalAddTindakanBtn').click(function(){
        $('#modalAddTindakan').modal('hide')
        $('#isiTdk').html('')
    })

    $('#addTindakanBtn').click(function(){
        var input = $('#inputAddTindakan').val()

        if (input == ''){
            var mandatori = '<p style="color: red; font-style: italic; font-size: small;">*Tindakan tidak boleh kosong</p>'
            $('#isiTdk').html(mandatori)
        } else {
            var id = sessionStorage.getItem('sesId')
            $.ajax({
                url: 'http://localhost:81/api/doctortreatment/'+id,
                type: 'GET',
                success: function (data) {
                    var kondisi = true
                    for(i=0;i<data.length;i++){
                        if(data[i].name.toLowerCase() == input.toLowerCase()){
                            kondisi = false
                        }
                      
                    }  
                    if(kondisi == true){
                        postTindakan()
                    }else {
                        $('#modalAddTindakan').modal('hide')
                    }          
                }
            })

        }
    })

    function postTindakan(){
        var obj = {}
            obj.name = $('#inputAddTindakan').val()
            obj.doctorId = sessionStorage.getItem('sesId')
            obj.createdBy = sessionStorage.getItem('idb')

            var dataJson = JSON.stringify(obj)

            $.ajax({
                url:'http://localhost:81/api/doctortreatment/add' , 
                type:'POST',
                contentType:'application/json',
                data: dataJson,
                success:function(data){
                    if(data.result != "tindakan berhasil ditambahkan"){
                        // alert(data.result)
                    } else {
                        $('#inputAddTindakan').val('')
                        $('#isiTdk').html('')
                        $('#modalAddTindakan').modal('hide')
                        var result = '<h5>'+data.result+'</h5>'
                        $('#resultSukses').html(result)
                        $('#modalSuksesAdd').modal('show')
                        isiContentTindakanDokter()
                        
                    }
                }
            })
    }

    function bukaDelTindakan(){
        var idT = sessionStorage.getItem('idTdk')
        $.ajax({
            url: 'http://localhost:81/api/doctortreatment/del/'+idT,
            type: 'GET',
            success: function (data) {
                var isiTindakan = '<h5>Anda setuju untuk menghapus tindakan '+data.name+'</h5>'
                $('#modalDelTindakan').modal('show')
                $('#pesanDelTindakan').html(isiTindakan)
                

            }

        })

    }

    $('#DelTindakanBtn').click(function(){
        // alert("OK")
        hapusTindakan()
        
    })
    

    $('#batalDelTindakanBtn').click(function(){
        $('#modalDelTindakan').modal('hide')
    })

    function hapusTindakan(){
        var idTdk = sessionStorage.getItem('idTdk')
        var delBy = sessionStorage.getItem('idb')
        
        $.ajax({
            url:'http://localhost:81/api/doctortreatment/delete/'+ delBy + '/'+ idTdk,
            type:'DELETE',
            contentType:'application/json',
            success:function(data){
                $('#modalDelTindakan').modal('hide')
                $('#modalSuksesDel').modal('show')
                
                isiContentTindakanDokter()
            }
        })
        
    }

    // ------------------- Tambah Spesialiasi -------------------
    function isiContentSpesialisasiDokter(){
        var id = sessionStorage.getItem('idb')
        $.ajax({
            url: 'http://localhost:81/api/doctorspecialization/'+id,
            type: 'GET',
            success: function (data) {          
                var idCrSpecialization = data.id
                sessionStorage.setItem('idCrSp', idCrSpecialization) 
                    
                if(data.name == null){
                    var spesialisasi = ''
                    spesialisasi += '<h3 class="text-primary" name="'+data.id+'" >Anda belum menambahkan Spesialisasi</h3>' 
                    $('.content-profil').html(spesialisasi)

                    var buttonTambah = ''
                    buttonTambah += '<button class="btn btn-primary btn-lg" id="addSpesialisasi" style="border-radius: 50%;"><i class="fa fa-plus"></i></button>'
                    $('#button-tambah').html(buttonTambah)
                } else {
                    var spesialisasi = ''
                    spesialisasi += '<h3 class="text-primary" name="'+data.id+'" > Spesialis '+data.name+'</h3>' 
                    $('.content-profil').html(spesialisasi)

                    var spsAdd = data.name
                    sessionStorage.setItem('idSpsAdd', spsAdd)

                    var buttonTambah = ''
                    buttonTambah += '<button class="btn btn-primary btn-lg" id="editSpesialisasi" style="border-radius: 50%;"><i class="fa fa-pencil "></i></button>'
                    $('#button-tambah').html(buttonTambah)

                }
            
                $('#addSpesialisasi').click(function(){
                    $('#modalAddPilihSpesialisasi').modal('show')
                    isiSpesialisasi()
                })

                $('#editSpesialisasi').click(function(){
                    $('#modalEditPilihSpesialisasi').modal('show')
                    isiSpesialisasi()
                })



                

                // $('#addTindakan').click(function(){
        
                //     $('#modalAddTindakan').modal('show')
                // })

                // $('.deleteTindakan').click(function(){
                    
                //     var idTindakan = $(this).attr('name')
                //     sessionStorage.setItem('idTdk', idTindakan)
                //     bukaDelTindakan()
                    
                // })

            }
        })
        
    }

    $('.klikSpesialisasi').click(function(){
        isiContentSpesialisasiDokter();
    })

    function isiSpesialisasi() {
        $.ajax({
            url: 'http://localhost:81/api/specialization/',
            type: 'GET',
            success: function (data) {
                txt = '<option></option>'
                for (i = 0; i < data.length; i++) {
                    txt += '<option data-id="'+data[i].id+'">' + data[i].name + '</option>'
                }
                $('.inputAddPilihanSpesialisasi').html(txt)
                $('.inputEditPilihanSpesialisasi').html(txt)
            }
        })
        
    }

    $('#btnAddSpesialisasi').click(function(){
        
        var pilih = $('.inputAddPilihanSpesialisasi').val()
        if(pilih == ''){
            var mandatori = '<p style="color: red; font-style: italic; font-size: small;">*Pilihan Spesialisasi tidak boleh kosong</p>'
            $('.isiMdtrSpsAdd').html(mandatori)
        }else {
            
            var obj = {}
            obj.specializationId = $('.inputAddPilihanSpesialisasi option:selected').data('id')
            obj.doctorId = sessionStorage.getItem('sesId')
            obj.createdBy = sessionStorage.getItem('idb')

            var dataJson = JSON.stringify(obj)

            $.ajax({
                url:'http://localhost:81/api/doctorspecialization/add' , 
                type:'POST',
                contentType:'application/json',
                data: dataJson,
                success:function(data){
                    if(data.result != "spesialisasi berhasil ditambahkan"){
                        // alert(data.result)
                    } else {
                        // $('#inputAddTindakan').val('')
                        $('.isiMdtrSpsAdd').html('')
                        $('#modalAddPilihSpesialisasi').modal('hide')
                        var result = '<h5>'+data.result+'</h5>'
                        $('.resultSuksesAddSps').html(result)
                        $('#modalSuksesAddSps').modal('show')
                        isiContentSpesialisasiDokter()
                        isiProfilDokter()
                        
                    }
                }
            })
        }
    
    })

    $('#btnBatalAddSpesialisasi').click(function(){
        
        $('.isiMdtrSpsAdd').html('')
        $('#modalAddPilihSpesialisasi').modal('hide')
    })


    $('#btnEditSpesialisasi').click(function(){
        var pilih = $('.inputEditPilihanSpesialisasi').val()
        
        if(pilih == ''){
            var mandatori = '<p style="color: red; font-style: italic; font-size: small;">*Pilihan Spesialisasi tidak boleh kosong</p>'
            $('.isiMdtrSpsEdit').html(mandatori)
        }else {

            var spsBeforeEdit = sessionStorage.getItem('idSpsAdd')
            var spsEdit = $('.inputEditPilihanSpesialisasi').val()
            
            if(spsEdit == spsBeforeEdit){
                $('#modalEditPilihSpesialisasi').modal('hide')
                // var result = '<h5>Spesialisasi sudah digunakan sebelumnya</h5>'
                // $('#modalTitle').html('Gagal')
                // $('.resultSuksesEditSps').html(result)
                // $('#modalSuksesEditSps').modal('show')
            } else {
                var idCrrSps = sessionStorage.getItem('idCrSp')
                var obj ={}
                obj.specializationId = $('.inputEditPilihanSpesialisasi option:selected').data('id')
                obj.doctorId = sessionStorage.getItem('sesId')
                obj.modifiedBy = sessionStorage.getItem('idb')
                var dJson = JSON.stringify(obj)

                $.ajax({
                    url:'http://localhost:81/api/doctorspecialization/edit/'+idCrrSps ,
                    type:'PUT',
                    contentType:'application/json',
                    data:dJson,
                    success:function(data){
                        
                            $('.isiMdtrSpsEdit').html('')
                            $('#modalEditPilihSpesialisasi').modal('hide')
                            var result = '<h5>'+data.result+'</h5>'
                            $('#modalTitle').html('Sukses')
                            $('.resultSuksesEditSps').html(result)
                            $('#modalSuksesEditSps').modal('show')
                            isiContentSpesialisasiDokter()
                            isiProfilDokter()
                            
        
                    }
                })
            }
            
        }
    
    })

    $('#btnBatalEditSpesialisasi').click(function(){
        $('.isiMdtrSpsEdit').html('')
        $('#modalEditPilihSpesialisasi').modal('hide')
    })
    










    // ------------------------- --------------------

    $('.klikAktifitas').click(function(){
        var aktifitas = '<h3>Aktifitas ... </h3>'
        $('.content-profil').html(aktifitas)
        $('#button-tambah').html('')
    })

    $('.klikKonsultasi').click(function(){
        var konsultasi = '<h3>Konsultasi ... </h3>'
        $('.content-profil').html(konsultasi)
        $('#button-tambah').html('')
    })

    $('.klikPengaturan').click(function(){
        var pengaturan = '<h3>Pengaturan ... </h3>'
        $('.content-profil').html(pengaturan)
        $('#button-tambah').html('')
    })



    
})