$(document).ready(function () {

    getDetail()
    getLokasiPraktek()
    function getDetail() {
        let id = sessionStorage.getItem('idd')
        $.ajax({
            url: "http://localhost:81/api/detaildoctor/getbyid/" + id,
            type: "GET",
            success: function (data) {
                // console.log(data)
                $('#namadok').html(data.fullname)
                $('#page').html(data.fullname)
                $('#spsdok').html(' Dokter ' + data.specialization)
                $('#expdok').html(data.experience + ' tahun Pengalaman')
                if (data.image == null || data.image == '') {
                    $('#fotoprofil').attr('src', data.image_path);
                } else {
                    var image = 'http://localhost:81/api/detaildoctor/getimg/' + id
                    $('#fotoprofil').attr('src', image)
                }
            }
        })
        
        $.ajax({
            url: "http://localhost:81/api/detaildoctor/tindakan/" + id,
            type: "GET",
            success: function (data) {
                var txt = ''
                for (let i = 0; i < data.length; i++) {
                    txt += '<li><h5>- '+data[i].tindakan+'</h5></li>'
                }
                $('#tindakan').html(txt)
            }
        })

        $.ajax({
            url: "http://localhost:81/api/detaildoctor/praktek/" + id,
            type: "GET",
            success: function (data) {
                var txts = ''
                for (let i = 0; i < data.length; i++) {
                    var mulai = data[i].start_date
                    var selesai = data[i].end_date
                    var thisyear = new Date().getFullYear()
                    if (selesai == thisyear) {
                        selesai = 'sekarang'
                    }
                    txts += '<li class="my-3"><h5>'+data[i].name+', '+data[i].lokasi+'</h5>'
                    txts += '<div class="d-flex justify-content-between ms-3"><p>  Dokter '+ data[i].specialization+'</p>'
                    txts += '<p>'+mulai+' - '+selesai+'</p></div></li>'
                }
                $('#praktek').html(txts)
            }
        })

        $.ajax({
            url: "http://localhost:81/api/detaildoctor/pendidikan/" + id,
            type: "GET",
            success: function (data) {
                var txtp = ''
                for (let i = 0; i < data.length; i++) {
                    txtp += '<li class="my-3"><h5>'+data[i].institution_name+'</h5>'
                    txtp += '<div class="d-flex justify-content-between ms-3"><p> '+data[i].major+'</p><p> '+data[i].end_year+'</p></div></li>'
                }
                $('#pendidikan').html(txtp)
            }
        })
    }

    function getLokasiPraktek() {
        let id = sessionStorage.getItem('idd')
        $.ajax({
            url: "http://localhost:81/api/detaildoctor/lokpraktek/" + id,
            type: "GET",
            success: function (data) {
                var txt=''
                for (let i = 0; i < data.length; i++) {
                    txt += '<div class="card mt-5" style="border-color: #4965a1;">'
                    txt += '<div class="card-header bg-transparent">'
                    txt += '<div class="row px-2">'
                    txt += '<div class="col-12 col-md-9 p-3">'
                    txt += '<h4>'+data[i].faskes+'</h4>'
                    txt += '<p class="ms-3 mt-0">Poliklinik '+data[i].specialization+'</p>'
                    txt += '<p class="ms-3 mt-0 d-flex align-self-center"><i class="material-icons">location_on</i> '+data[i].full_address+'</p>'
                    txt += '</div><div class="col-12 col-md-3 p-3 d-flex justify-content-center">'
                    txt += '<ul class="align-self-center">'
                    txt += '<li class="d-flex justify-content-center">'
                    txt += '<p class="mt-0 text-primary text-center">Konsultasi mulai dari</p>'
                    txt += '</li><li class="d-flex justify-content-center">'
                    txt += '<p class="mt-0 text-primary">Rp '+data[i].min+'</p>'
                    txt += '</li></ul></div></div></div>'
                    txt += '<div class="accordion accordion-flush">'
                    txt += '<div class="accordion-item">'
                    txt += '<h4 class="accordion-header">'
                    txt += '<button class="accordion-button collapsed text-primary slidebtn" name="'+data[i].id+'" type="button" data-bs-toggle="collapse" data-bs-target="#slide'+i+'" aria-expanded="false" >Lihat jadwal praktek'
                    txt += '</button></h4>'
                    txt += '<div id="slide'+i+'" class="accordion-collapse collapse">'
                    txt += '<div class="accordion-body">'
                    txt += '<div class="row">'
                    txt += '<div class="col-md-9 " id="jadwal'+data[i].id+'">'
                    txt += '<h5>Senin       09.00 - 13.00</h5>'
                    txt += '</div><div class="col-md-3 d-flex justify-content-center chat">'
                    txt += '<button type="button" class="btn align-self-center">Buat Janji</button>'
                    txt += '</div></div></div></div></div></div></div>'
                }
                $('#lokasipraktek').html(txt)

                $('.slidebtn').click(function () {
                    var idmed = $(this).attr('name')
                    $(this).text(function (i,v) {
                        return v === 'Lihat jadwal praktek' ? 'Sembunyikan jadwal praktek' : 'Lihat jadwal praktek'
                    })
                    sessionStorage.setItem('idmed', idmed)
                    isiJadwal()
                })
            }
        })
    }

    function isiJadwal() {
        let idmed = sessionStorage.getItem('idmed')
        let id = sessionStorage.getItem('idd')
        $.ajax({
            url: "http://localhost:81/api/detaildoctor/jadwal/" + id+"/"+idmed,
            type: "GET",
            success: function (data) {
                var txt=''
                for (let i = 0; i < data.length; i++) {
                    txt += '<h5>'+data[i].day+', '+data[i].time_schedule_start+' - '+data[i].time_schedule_end+'</h5>'
                }
                $('#jadwal'+idmed).html(txt)
            }
        })
    }

    function parseTime(timeStr) {
        const [hours,minutes] = timeStr.split(':');
        return new Date(0,0,0,hours,minutes);
    }
    
    let id = sessionStorage.getItem('idd')
    $.ajax({
        url: "http://localhost:81/api/detaildoctor/online/" + id,
        type: "GET",
        success: function (data) {
            var day = new Date()
            var format = {weekday: 'long'};
            var today = day.toLocaleString('id-ID', format)
            var hours = day.getHours()
            var minutes = day.getMinutes()
            // console.log(today);
            // console.log(hours);
            // console.log(minutes);
            var timenow = hours+':'+minutes

            for (let i = 0; i < data.length; i++) {
                let start= data[i].time_schedule_start
                let end= data[i].time_schedule_end
                let starttime = parseTime(start)
                let endtime = parseTime(end)
                let currenttime = parseTime(timenow)
                // console.log(currenttime);
                // console.log(starttime);

                var txt = ''
                if (data[i].day == today && currenttime >= starttime && currenttime <= endtime) {
                    txt += '<button type="button" class="btn btn-lg align-self-center">Chat Dokter</button>'
                    txt += '<p class="mt-2 text-success d-flex justify-content-center">Online</p>'
                    txt += '<p class="mt-2 text-primary d-flex justify-content-center" id="hargachat"></p>'
                    $('#chatdokter').html(txt)
                    $.ajax({
                        url: "http://localhost:81/api/detaildoctor/harga/" + id ,
                        type: "GET",
                        success: function (data) {
                            $('#hargachat').html('Rp '+data.price)
                        }
                    })
                    break;
                } else{
                    txt += '<button type="button" class="btn btn-lg align-self-center" disabled=true>Chat Dokter</button>'
                    txt += '<p class="mt-2 text-secondary d-flex justify-content-center">Offline</p>'
                    $('#chatdokter').html(txt)
                }
                
            }
        }
    })
})