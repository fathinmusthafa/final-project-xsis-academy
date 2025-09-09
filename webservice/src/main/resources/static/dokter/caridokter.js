$(document).ready(function(){
    
    var pageStatus = $('#pageStatus').val()
    if(pageStatus == 'hasilcari'){
        isiHasilCari(0,4,'', '', '', '')
    }

    isiLokasi()
    isiTindakan()
    isiSpesialisasi()

    function isiLokasi() {
        $.ajax({
            url: 'http://localhost:81/api/location/list',
            type: 'GET',
            success: function (data) {
                
                txt = '<option></option>'
                for (i = 0; i < data.length; i++) {
                    txt += '<option data-id="'+data[i].id+'">' + data[i].name + '</option>'
                }
                $('.lokasi').html(txt)
            }
        })
    
    }

    function isiTindakan() {
        $.ajax({
            url: 'http://localhost:81/api/doctortreatment/',
            type: 'GET',
            success: function (data) {
                
                txt = '<option></option>'
                for (i = 0; i < data.length; i++) {
                    txt += '<option>' + data[i].name + '</option>'
                }
                $('.tindakan').html(txt)
            }
        })
    
    }

    function isiSpesialisasi() {
        $.ajax({
            url: 'http://localhost:81/api/specialization/',
            type: 'GET',
            success: function (data) {
                
                txt = '<option></option>'
                for (i = 0; i < data.length; i++) {
                    txt += '<option data-id="'+data[i].id+'">' + data[i].name + '</option>'
                }
                $('.spesialisasi').html(txt)
            }
        })
        
    }

    $('.menuBtnCari').click(function(){
        
                isiLokasi()
                isiTindakan()
                isiSpesialisasi()
                $('#modalCaridokter').modal('show')
               
                $('.modal-title').html('Cari Dokter')
                

    })


    $('.caridok').click(function(){
        
        var nama = $('.namaDokter').val()
        var loc = $('.lokasi').val()
        var spesialisasi = $('.spesialisasi').val()
        var tindakan = $('.tindakan').val()
        var spsid = $('.spesialisasi option:selected').data('id')
        var locid = $('.lokasi option:selected').data('id')

        sessionStorage.setItem('sesSpesialisasi', spesialisasi)
        sessionStorage.setItem('sesNama', nama)
        sessionStorage.setItem('sesLoc', loc)
        sessionStorage.setItem('sesTindakan', tindakan)
        sessionStorage.setItem('sesSpsId', spsid)
        sessionStorage.setItem('sesLocId', locid)
        
        if(spesialisasi != ''){
            window.open('/dokter', '_self')
        }else {
            var mandatori = '<p style="color: red; font-style: italic; font-size: small;">*Pilihan Spesialisasi harus diisi</p>'
            $('#isiSps').html(mandatori)
        }

    })

    $('.aturUlang').click(function(){
        isiLokasi()
        isiTindakan()
        isiSpesialisasi()
        $('.namaDokter').val('')
        
        $('#modalCaridokter').modal('show')
        $('.modal-title').html('Cari Dokter')
    })

    $('.ulangCari').click(function(){
        isiLokasi()
        isiTindakan()
        isiSpesialisasi()
        $('.namaDokter').val('')

        $('#modalUlangCaridokter').modal('show')
        $('.modal-title').html('Cari Dokter')
    })

    function isiHasilCari(page, size, sps, nm, lcs, tdk){
        
        var spsnm = sessionStorage.getItem('sesSpesialisasi')
        var nm = sessionStorage.getItem('sesNama')
        var lcsnm = sessionStorage.getItem('sesLoc')
        var tdk = sessionStorage.getItem('sesTindakan')
        var sps = sessionStorage.getItem('sesSpsId')
        var lcs = sessionStorage.getItem('sesLocId')

        var spsl = ''
        if(sps != ''){
            spsl = 'Spesialisasi '+spsnm
        }
        var lokasi = ''
        if(lcsnm != ''){
            lokasi = 'Lokasi '+lcsnm+', '
        }
        var nama = ''
        if(nm != ''){
            nama = 'Nama '+nm+', '
        }
        var tindakan = ''
        if(tdk != ''){
            tindakan = 'Tindakan '+tdk+', '
        }

        var p = '<p class="fs-5 mt-3">Hasil pencarian berdasarkan kata kunci: '+lokasi+nama+tindakan+spsl+'</p>'
        $('#isiPar').html(p)

        // if(nm == ''){
        //     nm = ''
        // }
        // if(lcsnm == ''){
        //     lcs = 0
        // }
        // if(sps == ''){
        //     sps = ''
        // }
        // if(tdk == ''){
        //     tdk = ''
        // }
        var filter = ''
        if(nm != ''){
            filter += '&nama='+nm+''
        }
        if(lcsnm != ''){
            filter += '&loc='+lcs+''
        }
        if(tdk != ''){
            filter += '&tindakan='+tdk+''
        }

        $.ajax ({
            url:'http://localhost:81/api/caridokter/?page='+page+'&size='+size+'&spesialisasi='+sps+''+filter+'',
            type: 'GET',
            success: function(data){
                var txt=''
                for(i=0;i<data.content.length;i++){

                    var id = data.content[i].id
        
                    txt+='<div class="col-6"><div class="card"> <div class="card-body"><div class="row">'
                    txt+='<div class="col-9"> <h4>'+data.content[i].fullname+'</h4>'
                    if(data.content[i].spesialisasi == null){
                        txt += '<p class="text-muted" style="font-size: 14px">Spesialisasi belum ditambahkan</p>'
                    } else {
                        txt+='<p class="text-muted" style="font-size: 14px">'+data.content[i].spesialisasi+'</p> '
                    }

                    $.ajax({
                        url: 'http://localhost:81/api/caridokter/experience/'+id,
                        type: 'GET',
                        success: function (data) {
                            var exp = '<p class="text-muted"  style="font-size: 14px">'+data.pengalaman+' Tahun Pengalaman</p>'
                            $('#exp'+data.id+'').html(exp)
                        }
                    })
                    // txt += '<p class="text-muted"  style="font-size: 14px">'+data.content[i].pengalaman+' Tahun Pengalaman</p>'
                    txt += '<div id="exp'+data.content[i].id+'"></div>'

                    $.ajax({
                        url: 'http://localhost:81/api/caridokter/office/'+id,
                        type: 'GET',
                        success: function (data) {
                            var rs = ""
                            for(j=0;j<data.length;j++){
                                rs +='<p name="'+data[j].idrs+'"><i class="fa-solid fa-hospital"></i>  '+data[j].rumahsakit+' ('+data[j].lok_kec+', '+data[j].lok_kota+')</p>'
                                $('#rs'+data[j].id+'').html(rs)
                                
                            }
                            
                        }
                    })

                    // txt+='<p><i class="fa-solid fa-hospital"></i>'+data.content[i].faskes+', ('+data.content[i].lokasi+')</p>'
                    txt += '<div id="rs'+data.content[i].id+'"></div>'
                    txt+='<button type="button" class="btn btn-outline-info mt-4 detailbtn" name="'+data.content[i].id+'" style="width: 360px;">Lihat Info Lebih Banyak</button></div>'
                    if (data.content[i].image_path == ''){
                        txt+='<div class="col-3"><div><img src="/img/default-profile-pic.jpg" alt="Gagal" class="rounded-circle" style="height: 100px; width: 100px;"></div>'
                    }
                    else if(data.content[i].image == null || data.content[i].image == ''){
                        txt+='<div class="col-3"><div><img src="'+data.content[i].image_path+'" alt="Gagal" class="rounded-circle" style="height: 100px; width: 100px;"></div>'
                    }else{
                        var idb = sessionStorage.getItem('idb')
                        var img = 'http://localhost:81/api/biodata/getimg/' + idb
                        txt+='<div class="col-3"><div><img src="'+img+'" alt="Gagal" class="rounded-circle" style="height: 100px; width: 100px;"></div>'
                    }

                    $.ajax({
                        url: 'http://localhost:81/api/caridokter/schedule/'+id,
                        type: 'GET',
                        success: function (data) {
                            // console.log(data);
                            var status = ''
                            var hari=['Minggu', 'Senin','Selasa','Rabu','Kamis','Jum&#39;at','Sabtu'];
                            var _hari = new Date().getDay();
                            var inputHari = hari[_hari];

                            var jam = new Date().getHours()
                            var menit = new Date().getMinutes()

                            var inputJam = jam+':'+menit

                            // Mengonversi string waktu menjadi objek Date
                            function parseTime(timeStr) {
                                const [hours, minutes] = timeStr.split(":");
                                return new Date(0, 0, 0, hours, minutes);
                            }
                            
                            let start = ''
                            let end = ''
                            let doctorId = ''

                            let validDays = [];

                            for (let j = 0; j < data.length; j++) {
                                if(data[j].time_schedule_start == null){
                                    start = '00:00'
                                }else {
                                    start = data[j].time_schedule_start
                                }
                                
                                if(data[j].time_schedule_end == null){
                                    end = '00:00'
                                }else {
                                    end = data[j].time_schedule_end
                                }

                                if(data[j].day == null){
                                    validDays.push('A')
                                }else{
                                    validDays.push(data[j].day)
                                }

                                doctorId = data[j].id

                                const startTime = parseTime(start);
                                const endTime = parseTime(end);
                                const inputTime = parseTime(inputJam);

                                if (validDays.includes(inputHari) && inputTime >= startTime && inputTime <= endTime) {
                                    status = 'Online'
                                    break
                                } else {
                                    status = 'Offline'
                                }

                            }

                            // console.log(status);
                            // console.log(validDays);
                           

                            let px = ''
                            if(status == 'Online'){
                                px += '<button type="button" class="btn btn-outline-info mt-4" style="height: 40px; width: 100px;">Chat </button>'
                            }else if( status == 'Offline'){
                                px += '<p class="mt-3 ms-4 ">Offline</p>'
                            }
                            $('#px'+doctorId+'').html(px)
    
                        }
                    })

                    txt+='<div><div id="px'+data.content[i].id+'"></div>'
                    txt+='<button type="button" class="btn btn-primary mt-2" style="height: 40px; width: 100px;">Buat Janji</button>'
                    txt+='</div></div></div></div></div></div>'
                }
                if(data.content.length == 0){
                    txt = '<h2>Data Dokter tidak ditemukan</h2>'
                    $('#hasilCariDokter').html(txt)
                } else {
                    $('#hasilCariDokter').html(txt)
                }
                
                // pagination
                var tpages = data.totalPages
                ptxt=''
                ptxt+='<button class="btn info"> << </button>'
                for(p=1;p<=tpages;p++){
                    ptxt+='<button class="btn info pagingBtn" value=" '+p+' " > '+p+'</button>'
                }
                ptxt+='<button class="btn info"> >> </button>'
                if(tpages == 0){
                    ptxt = ''
                }
                $('#hasilcariPagination').html(ptxt)

                $('.pagingBtn').click(function(){
                    var page = $(this).val()-1
                    var sps = sessionStorage.getItem('sesSpsId')
                    var nm = sessionStorage.getItem('sesNama')
                    var lcs = sessionStorage.getItem('sesLocId')
                    var tdk = sessionStorage.getItem('sesTindakan')
                    
                    isiHasilCari(page,4,sps, nm, lcs, tdk)
                })

                $('.detailbtn').click(function () {
                    var id = $(this).attr('name')
                    //session storage
                    sessionStorage.setItem('idd', id)
                    window.open('/detaildokter', '_self')
                })

            }
        })
    }

})
