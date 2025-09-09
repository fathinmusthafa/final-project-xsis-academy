
$(document).ready(function () {

    $(".xp-menubar").on('click', function () {
        $("#sidebar").toggleClass('active');
        $("#content").toggleClass('active');
    });

    $('.xp-menubar,.body-overlay').on('click', function () {
        $("#sidebar,.body-overlay").toggleClass('show-nav');
    });

    var pstatus = $('#pstatus').val()
    if (pstatus == 'dashboard') {
        revealMenu()
        revealSubmenu()
    } else if (pstatus == 'dashboardlogin') {
        sessionStorage.clear()
        revealMenu()
    }

    // Menu title
    $('.menuBtn').click(function () {
        var urls = $(this).attr('title')
        if (urls == 'home') {
            window.open("/", '_self')
        } else {
            $.ajax({
                url: urls,
                type: 'Get',
                dataType: 'html',
                success: function (data) {
                    $('#isiContent').html(data)
                }
            })
        }
    })

    // btn close
    $('.btn-close').click(function () {
        $('.modal').modal('hide')
        objRegis = {}
        objLupaPass = {}
    })

    // Overlay close
    // $(".modal").on("hidden.bs.modal", function (e) {
    //     $('.modal').modal('hide')
    //     objRegis = {}
    //     objLupaPass = {}
    // })


    // JS Pendaftaran / Sing Up
    // Post Register 
    var objRegis = {}
    $('#btnemail').click(function () {
        objRegis.email = $('#email').val()
        let inputEmail = /^[\w-]+(\.[\w-]+)*@([a-z0-9-]+(\.[a-z0-9-]+)*?\.[a-z]{2,6}|(\d{1,3}\.){3}\d{1,3})(:\d{4})?$/g
        var dJson = JSON.stringify(objRegis)
        $.ajax({
            url: 'http://localhost:81/api/user/getemail',
            type: 'post',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                if (data.result == "Email Sudah Terpakai") {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">' + '*' + data.result + '</p>'
                    $('#isiemail').html(mandatori)
                    // alert(data.result)
                } else if (data.result == "Email Sudah Terhapus") {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">' + '*' + data.result + '</p>'
                    $('#isiemail').html(mandatori)
                } else if (objRegis.email == "") {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Email tidak boleh kosong</p>'
                    $('#isiemail').html(mandatori)
                    // alert("Email tidak boleh kosong")
                } else if (inputEmail.test(objRegis.email) == false) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Format email tidak sesuai</p>'
                    $('#isiemail').html(mandatori)
                }
                else {
                    // console.log(objRegis)
                    $('#modalVerifikasiEmail').modal('toggle')
                    $('#modalVerifikasiEmail').modal('hide')
                    $('#modalKodeOTP').modal('show')
                    $('input[name=regisEmail]').val('');
                    $('#isiemail').html('');
                    sendEmail()
                }
            }
        })
    })

    // Kirim Email
    function sendEmail() {
        // alert(email)
        var data = JSON.stringify({ "tujuan": objRegis.email });
        $.ajax({
            url: 'http://localhost:81/api/email/kirim',
            type: 'POST',
            contentType: 'application/json',
            data: data,
            success: function (response) {
                console.log("Email berhasil dikirim, Otp anda adalah : " + response);
                hitungmundur();
                objRegis.otp = response
            }
        })
    }

    // Post OTP/Token
    $('#btntoken').click(function () {
        var obj = {}
        obj.token = $('#token').val()
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: 'http://localhost:81/api/token/addtoken',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                if (obj.token == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*OTP Tidak Boleh Kosong</p>'
                    $('#isiotp').html(mandatori)
                    // console.log(objRegis.otp)
                    // alert(data.result)
                } else if (obj.token != objRegis.otp) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*OTP Tidak sama</p>'
                    $('#isiotp').html(mandatori)
                } else if (obj.token == objRegis.otp) {
                    $('#modalKodeOTP').modal('toggle')
                    $('#modalKodeOTP').modal('hide')
                    $('#modalMasukanPassword').modal('show')
                    $('input[name=regisOtp]').val('');
                    $('#isiotp').html('');
                }
            }
        })
    })


    // Post Password
    $('#btnpassword').click(function () {
        var obj = {}
        obj.email = objRegis.email
        objRegis.password = $('#password').val()
        var pass = $('#password2').val()
        let inputPass = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%?&])[A-Za-z\d@$!%?&]{8,}$/;
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: 'http://localhost:81/api/user/getpassword',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                if (objRegis.password == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Password tidak boleh kosong</p>'
                    $('#isipass').html(mandatori)
                    $('#isipass2').html('')
                    // alert("Email tidak boleh kosong")
                } else if (pass == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Konfirmasi Password tidak boleh kosong</p>'
                    $('#isipass2').html(mandatori)
                    $('#isipass').html('')
                } else if (objRegis.password == '' && pass == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Inputan tidak boleh kosong</p>'
                    $('#isipass').html(mandatori)
                    $('#isipass2').html(mandatori)
                } else if (objRegis.password != '' && pass != '' && objRegis.password != pass) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Password tidak sama</p>'
                    $('#isipass2').html(mandatori)
                    $('#isipass').html('')
                } else if (objRegis.password != '' && pass != '' && !inputPass.test(objRegis.password)) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Password minimal 8 karakter, harus mengandung huruf besar, huruf kecil, angka, dan special character</p>'
                    $('#isipass').html(mandatori)
                    $('#isipass2').html(mandatori)
                } else {
                    $('#modalMasukanPassword').modal('toggle')
                    $('#modalMasukanPassword').modal('hide')
                    $('#modalDaftar').modal('show')
                    $('input[name=regisPass1]').val('');
                    $('input[name=regisPass2]').val('');
                    $('#isipass').html('')
                    $('#isipass2').html('')
                    // console.log(objRegis.password)
                    // console.log(objRegis.email)
                    role()
                }
            }
        })
    })

    // Post Daftar
    var objDaftar = {}
    $('#btndaftar').click(function () {
        var biodata = {
            fullname: $('#inputnama').val(),
            mobilePhone: $('#inputnoHp').val()
        }
        var user = {
            email: objRegis.email,
            password: objRegis.password,
            roleId: objRegis.idRoles
        }
        var requestData = {
            biodata: biodata,
            user: user
        }
        // obj.roleId = $('#idRole').val()
        var dJson = JSON.stringify(requestData)
        // console.log(objRegis.idRoles)
        $.ajax({
            url: 'http://localhost:81/api/biodata/pendaftaran',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                console.log(data)
                // get last id regis
                $.ajax({
                    url: 'http://localhost:81/api/biodata/getLastIdBio',
                    type: 'GET',
                    success: function (data) {
                        // console.log(data)
                        // console.log("Ini ID BIO 2 : " + objDaftar.NewIdBio)

                        // untuk mendapatkan id bio
                        objDaftar.NewIdBio = data
                        // Kondisi untuk daftar sesuai Role
                        if (objRegis.idRoles == 1) {
                            tableadmin()
                        } else if (objRegis.idRoles == 2) {
                            tablePasien()
                        } else if (objRegis.idRoles == 3) {
                            tableDoctor()
                        }
                    }
                })
                $('#modalDaftar').modal('hide')
                $('#isinama').html('')
                $('#inputnama').html('')
                $('#inputnoHp').html('')
                console.log("Pendaftaran Berhasil")
            },
            error: function () {
                // Memunculkan mandatori di bawah input fullname
                var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Nama tidak boleh kosong</p>'
                $('#isinama').html(mandatori)
                // memunculkan Respon error di console 
                console.error('Gagal melakukan registrasi');
            }
        })

        // get code role
        $.ajax({
            url: 'http://localhost:81/api/role/getrole',
            type: 'GET',
            success: function (data) {
                // console.log(data[0].code)
                objDaftar.CodeAdmin = data[0].code
                objDaftar.codePasien = data[1].code
                objDaftar.codeDokter = data[2].code
                objDaftar.codeFaskes = data[3].code
            }
        })


    })

    // untuk membuka modal daftar dari login
    $('#regis').click(function () {
        $('#modalLogin').modal('hide')
        $('#modalVerifikasiEmail').modal('show')
    })

    // insert data table Admin
    function tableadmin() {
        obj = {}
        obj.biodataId = objDaftar.NewIdBio
        obj.code = objDaftar.CodeAdmin
        obj.createdBy = objDaftar.NewIdBio
        console.log("Ini ID BIO : " + objDaftar.NewIdBio)
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: "http://localhost:81/api/admin/daftar",
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
                console.log("berhasil input ke table admin")
            }
        })
    }

    // untuk isi table pasien
    function tablePasien() {
        obj = {}
        obj.biodataId = objDaftar.NewIdBio
        obj.createdBy = objDaftar.NewIdBio
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: "http://localhost:81/api/customer/daftar",
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
                console.log("berhasil input ke table Customer")
            }
        })
    }

    // Untuk isi Table Doctor
    function tableDoctor() {
        obj = {}
        obj.biodataId = objDaftar.NewIdBio
        obj.createdBy = objDaftar.NewIdBio
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: "http://localhost:81/api/doctor/daftar",
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
                console.log("berhasil input ke table Doctor")
            }
        })
    }
    // Tutup Pendaftaran / Sing Up


    function getSelectedId() {
        objRegis.idRoles = $('.showrole').val(); // Mengambil idRole yang dipilih dari elemen select
    }


    //option role pendaftaran
    function role() {
        var txt = ''
        // var idRoles = []; // Array untuk menyimpan ID roles

        $.ajax({
            url: 'http://localhost:81/api/role/getrole',
            type: 'GET',
            success: function (data) {
                txt = '<option></option>'
                for (i = 0; i < data.length; i++) {
                    // var id = data[i].id; // Menangkap ID dari value
                    // idRoles.push(id); // Menambahkan ID ke dalam array
                    txt += '<option value= "' + data[i].id + '" id="idRole" >' + data[i].name + '</option>'
                    if (i >= 2) {
                        break
                    }
                }
                // objRegis.idRoles = idRoles
                $('.showrole').html(txt)
                // Menambahkan event listener untuk onchange event
                $('.showrole').on('change', function () {
                    getSelectedId(); // Memanggil fungsi getSelectedId saat pilihan diubah
                });
                // $('.showrole').change(function () {
                //     var selectedId = $(this).children("option:selected").val(); // Mendapatkan idRole yang dipilih
                //     objRegis.idRoles = selectedId; // Menyimpan idRole yang dipilih ke objek objRegis
                // })
            }
        })
    }

    // JS Login / Sing In 

    // Post Login
    // $('.loginbtn').click(function () {
    //     // var email = $('.inputlogin').eq(0).val()
    //     obj = {}
    //     obj.email = $('.inputlogin').eq(0).val()
    //     obj.password = $('.inputlogin').eq(1).val()
    //     var dJson = JSON.stringify(obj)
    //     // get api user
    //     $.ajax({
    //         url: "http://localhost:81/api/user/login",
    //         type: 'Post',
    //         contentType: 'application/json',
    //         data: dJson,
    //         success: function (data) {
    //             // alert(data.id)
    //             var idr = data.role_id
    //             var idb = data.id
    //             window.open("/setsession/" + data.fullname, '_self') // yang di lempar id + namapanjang
    //             sessionStorage.setItem('idr', idr)
    //             sessionStorage.setItem('idb', idb)
    //         },
    //         error: function (xhr) {
    //             var errorMessage = xhr.responseText
    //             // pesan error
    //             var mandatori = '<p style="color: red; font-style: italic; font-size:small;">' + '*' + errorMessage + '</p>'
    //             $('#isipassword').html(mandatori)
    //         }
    //     })
    // })

    // var objlogin = {}
    // $('.loginbtn').click(function () {
    //     var ok = confirm("yakin login?")
    //     if (ok == true) {
    //         obj = {}
    //         obj.email = $('.inputlogin').eq(0).val()
    //         obj.password = $('.inputlogin').eq(1).val()
    //         var dJson = JSON.stringify(obj)
    //         // get api user
    //         $.ajax({
    //             url: "http://localhost:81/api/user/login",
    //             type: 'Post',
    //             contentType: 'application/json',
    //             data: dJson,
    //             success: function (data) {
    //                 if (data.login_attempt < 3) {
    //                     var idr = data.role_id
    //                     var idb = data.id
    //                     window.open("/setsession/" + data.fullname, '_self') // yang di lempar id + namapanjang
    //                     sessionStorage.setItem('idr', idr)
    //                     sessionStorage.setItem('idb', idb)
    //                     objlogin.last = data.last_login

    //                 } else {
    //                     alert("Akun terkunci!")
    //                 }
    //             },
    //             error: function (xhr) {
    //                 var errorMessage = xhr.responseText
    //                 var mandatori = '<p style="color: red; font-style: italic; font-size:small;">' + '*' + errorMessage + '</p>'
    //                 $('#isipassword').html(mandatori)
    //             }
    //         })
    //     }
    // })

    var objlogin = {}
    $('.loginbtn').click(function () {
        obj = {}
        obj.email = $('.inputlogin').eq(0).val()
        obj.password = $('.inputlogin').eq(1).val()
        var dJson = JSON.stringify(obj)
        // get api user
        $.ajax({
            url: "http://localhost:81/api/user/login",
            type: 'Post',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                // alert(data.fullname)
                if (data.login_attempt < 3) {
                    var idr = data.role_id
                    var idb = data.id
                    var nm = data.fullname
                    window.open("/setsession/" + data.fullname, '_self') // yang di lempar id + namapanjang
                    sessionStorage.setItem('idr', idr)
                    sessionStorage.setItem('idb', idb)
                    sessionStorage.setItem('namaBio', nm)
                    objlogin.last = data.last_login
                } else if (data.login_attempt >= 3) {
                    alert("Akun terkunci!")
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Akun Terkunci</p>'
                    $('#isipassword').html(mandatori)
                }
            },
            error: function (xhr) {
                var errorMessage = xhr.responseText
                var mandatori = '<p style="color: red; font-style: italic; font-size:small;">' + '*' + errorMessage + '</p>'
                $('#isipassword').html(mandatori)
                lock()
            }
        })
    })

    function lock() {
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: "http://localhost:81/api/user/lockUser",
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
                // alert("Akun terkunci!")
                // var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Akun Terkunci</p>'
                // $('#isipassword').html(mandatori)
                // location.reload()
            }
        })

    }


    //profil
    $('#idProfil').click(function () {
        let idr = sessionStorage.getItem('idr')
        if (idr == 3) {
            window.open('/profildokter', '_self')
        } else {
            window.open('/psl', '_self')//_self, supaya ga buka tab baru
        }
    })

    //logout
    $('#idLogout').click(function () {
        var now = new Date().getTime(); // Waktu sekarang
        window.open('/logout/', '_self')//_self, supaya ga buka tab baru
        sessionStorage.clear()
        objlogin.last = now

        // alert(objlogin.last)

    })

    $('#idlogin').click(function () {
        $('#modalLogin').modal('show')
    })

    // JS untuk modal LUPA PASSWORD     
    // Untuk membuka Modal lupa Password dari Login
    $('#forgotpass').click(function () {
        $('#modallupaPass').modal('show')
        $('#modalLogin').modal('hide')
    })

    // button lupa password 
    var objLupaPass = {}
    $('#btnlupapass').click(function () {
        objLupaPass.email = $('#email2').val()
        let inputEmail = /^[\w-]+(\.[\w-]+)*@([a-z0-9-]+(\.[a-z0-9-]+)*?\.[a-z]{2,6}|(\d{1,3}\.){3}\d{1,3})(:\d{4})?$/g
        var dJson = JSON.stringify(objLupaPass)
        // console.log(objLupaPass.email)
        $.ajax({
            url: 'http://localhost:81/api/user/getemail2',
            type: 'post',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {

                objLupaPass.id = data.id
                objLupaPass.emails = data.email
                objLupaPass.pass = data.password

                $('#modallupaPass').modal('toggle')
                $('#modallupaPass').modal('hide')
                $('#modalverivikasiOtp').modal('show')
                $('input[name=EmailLupaPass]').val('')
                $('#isiemail2').html('');
                sendEmail2()

                // Memasukan Password lama ke table resert password
                var obj = {}
                obj.oldPassword = objLupaPass.pass
                var dJson = JSON.stringify(obj)
                $.ajax({
                    url: 'http://localhost:81/api/user/insert',
                    type: "Post",
                    contentType: "application/json",
                    data: dJson,
                    success: function (data) {
                        getlastid()
                    }
                })
            },
            error: function (xhr) {
                var errorMessage = xhr.responseText
                if (objLupaPass.email == "") {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Email tidak boleh kosong</p>'
                    $('#isiemail2').html(mandatori)
                    // alert("Email tidak boleh kosong")
                } else if (inputEmail.test(objLupaPass.email) == false) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;" class="error">*Format email tidak sesuai</p>'
                    $('#isiemail2').html(mandatori)
                } else {
                    // pesan error
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">' + '*' + errorMessage + '</p>'
                    $('#isiemail2').html(mandatori)
                }
            }
        })
    })
    
    // Mendapatkan id trakhir dari insert old password
     // Untuk mendapatkan id ke berapa
    function getlastid() {
        $.ajax({
            url: 'http://localhost:81/api/user/resetpassword/getid',
            type: 'GET',
            success: function (data) {
                console.log(data);
                objLupaPass.idLastOldPass = data
            }
        })
    }

    // Kirim Email
    function sendEmail2() {
        // alert(email)
        var data = JSON.stringify({ "tujuan": objLupaPass.email });
        $.ajax({
            url: 'http://localhost:81/api/email/kirim2',
            type: 'POST',
            contentType: 'application/json',
            data: data,
            success: function (response) {
                console.log("Email berhasil dikirim, Otp anda adalah : " + response);
                hitungmundur();
                objLupaPass.otp = response
            }
        })
    }

    // Insert password yang di dapat login

    // button Konfrim email
    $('#btnkonfrimOtp').click(function () {
        var obj = {}
        obj.token = $('#token2').val()
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: 'http://localhost:81/api/token/addtoken2',
            type: 'POST',
            contentType: 'application/json',
            data: dJson,
            success: function (data) {
                console.log(objLupaPass.id)
                console.log(objLupaPass.emails)
                if (obj.token == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*OTP Tidak Boleh Kosong</p>'
                    $('#isiotp2').html(mandatori)
                    // console.log(objLupaPass.otp)
                    // alert(data.result)
                } else if (obj.token != objLupaPass.otp) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*OTP Tidak sama</p>'
                    $('#isiotp2').html(mandatori)
                } else if (obj.token == objLupaPass.otp) {
                    $('#modalverivikasiOtp').modal('toggle')
                    $('#modalverivikasiOtp').modal('hide')
                    $('#modalsetPass').modal('show')
                    $('input[name=OtpLupaPass]').val('');
                    $('#isiotp2').html('');

                }
            }
        })
    })

    // Set Password pada Lupa Password
    $('#btnpassLupa').click(function () {
        var obj = {}
        obj.password = $('#updatePass').val()
        objLupaPass.pass2 = $('#updatePass2').val()
        obj.newPassword = objLupaPass.pass2
        obj.createdBy = objLupaPass.id
        let inputPass = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%?&])[A-Za-z\d@$!%?&]{8,}$/;
        var dJson = JSON.stringify(obj)
        $.ajax({
            url: 'http://localhost:81/api/user/editPassword/' + objLupaPass.id,
            type: "PUT",
            contentType: "application/json",
            data: dJson,
            success: function (data) {
                console.log(data);
                $('#modalsetPass').modal('hide')
                $('input[name=setpasslupa]').val('');
                $('input[name=konfrimpassLupa]').val('');
                $('#isilupaPass').html('');
                $('#isilupaPass2').html('');

                // untuk isi new password dari lupa password
                // Tetepi dinamis
                $.ajax({
                    url: 'http://localhost:81/api/user/newpass/' + objLupaPass.idLastOldPass,
                    type: "Post",
                    contentType: "application/json",
                    data: dJson,
                    success: function (data) {
                    }
                })
            },
            error: function (xhr) {
                var errorMessage = xhr.responseText
                if (obj.password == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">' + '*' + errorMessage + '</p>'
                    $('#isilupaPass').html(mandatori)
                    $('#isilupaPass2').html('')
                } else if (objLupaPass.pass2 == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Konfrimasi Password Tidak boleh kosong</p>'
                    $('#isilupaPass').html('')
                    $('#isilupaPass2').html(mandatori)
                } else if (obj.password == '' && objLupaPass.pass2 == '') {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Inputan Tidak boleh kosong</p>'
                    $('#isilupaPass').html(mandatori)
                    $('#isilupaPass2').html(mandatori)
                } else if (obj.password != '' && objLupaPass.pass2 != '' && obj.password != objLupaPass.pass2) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Password tidak sama</p>'
                    $('#isilupaPass').html(mandatori)
                    $('#isilupaPass2').html(mandatori)
                } else if (obj.password != '' && objLupaPass.pass2 != '' && !inputPass.test(obj.password)) {
                    var mandatori = '<p style="color: red; font-style: italic; font-size:small;">*Password minimal 8 karakter, harus mengandung huruf besar, huruf kecil, angka, dan special character</p>'
                    $('#isilupaPass').html(mandatori)
                    $('#isilupaPass2').html(mandatori)
                }
            }

        })
    })

    // Tutup JS Modal LUPA PASSWORD

    $('.btn-close').click(function () {
        window.open("/", '_self')
    })

    //Menampilkan Menu di Dashboard
    function revealMenu() {
        let idr = sessionStorage.getItem('idr')
        if (idr == null || idr == '') {
            idr = 5
        }
        $.ajax({
            url: 'http://localhost:81/api/menu/byrole/' + idr,
            type: 'GET',
            success: function (data) {
                // console.log(data)
                var txt = ''
                for (let i = 0; i < data.length; i++) {
                    var menuId = data[i].menu_id
                    var menuname = data[i].menu_name.replace(" ", "")
                    if (menuId == 2 || menuId == 3) {
                        txt += '<div class="col">'
                        txt += '<a href="#" class="' + menuname + '" data-bs-toggle="modal" data-bs-target="#modal' + menuname + '">'
                        txt += '<div class="card text-center h-100">'
                        txt += '<span class="material-icons mt-2" style="font-size: 70px">' + data[i].big_icon + '</span>'

                        txt += '<div class="card-body">'
                        txt += '<h5 class="card-title">' + data[i].menu_name + '</h5>'
                        txt += '<p class="card-text">' + data[i].role_name + '</p>'
                        txt += '</div></div></a></div>'
                    } else {
                        txt += '<div class="col">'
                        txt += '<a href="' + data[i].url + '" class="menuBtn">'
                        txt += '<div class="card text-center h-100">'
                        txt += '<span class="material-icons mt-2" style="font-size: 70px">' + data[i].big_icon + '</span>'

                        txt += '<div class="card-body">'
                        txt += '<h5 class="card-title">' + data[i].menu_name + '</h5>'
                        txt += '<p class="card-text">' + data[i].role_name + '</p>'
                        txt += '</div></div></a></div>'
                    }
                }
                $('#isiContent').html(txt)
            }
        })
    }

    // Menampilkan Menu Sidebar
    function revealSubmenu() {
        let idr = sessionStorage.getItem('idr')
        $.ajax({
            url: 'http://localhost:81/api/menu/getsubmenu/' + idr,
            type: 'GET',
            success: function (data) {
                var txts = ''
                for (let i = 0; i < data.length; i++) {
                    if (data[i].parent_id == null) {
                        var menuname = data[i].menu_name.replace(" ", "").toLowerCase()
                        txts += '<li class="dropdown">'
                        txts += '<a href="' + data[i].url + '" data-bs-toggle="collapse" role="button" aria-expanded="false" data-bs-target="#' + menuname + '" class=" " id="sidebar' + data[i].menu_id + '">'
                        txts += '<i class="material-icons"> ' + data[i].small_icon + ' </i> ' + data[i].menu_name + ' </a>'
                        txts += '<ul class="collapse list-unstyled menu" id="' + menuname + '">'

                        for (let j = 0; j < data.length; j++) {
                            if (data[j].parent_id == data[i].menu_id) {
                                txts += '<li><a class="submenu" href="' + data[j].url + '"> '
                                txts += '<i class="material-icons"> ' + data[j].small_icon + ' </i> ' + data[j].menu_name + ' </a> '
                                txts += '</li>'
                            }
                        }
                        txts += '</ul></li>'
                    }
                }
                $('#sidebarMenu').html(txts)
                addtoggle()
            }
        })
    }

    function addtoggle() {
        let idr = sessionStorage.getItem('idr')
        $.ajax({
            url: 'http://localhost:81/api/menu/gettoggle/' + idr,
            type: 'GET',
            success: function (data) {
                for (let i = 0; i < data.length; i++) {
                    $('#sidebar' + data[i].parent_id).attr('class', 'dropdown-toggle');
                }
            }
        })
    }

    function kirimulangotp() {
        // alert(email)
        var data = JSON.stringify({ "tujuan": objRegis.email });
        $.ajax({
            url: 'http://localhost:81/api/email/kirim-ulang',
            type: 'POST',
            contentType: 'application/json',
            data: data,
            success: function (response) {
                console.log("Email berhasil dikirim, Otp anda adalah : " + response);
                hitungmundur();
                objRegis.otp = response
            }
        })
    }

    function kirimulangotp2() {
        // alert(email)
        var data = JSON.stringify({ "tujuan": objLupaPass.email });
        $.ajax({
            url: 'http://localhost:81/api/email/kirim-ulang',
            type: 'POST',
            contentType: 'application/json',
            data: data,
            success: function (response) {
                console.log("Email berhasil dikirim, Otp anda adalah : " + response);
                hitungmundur();
                objRegis.otp = response
            }
        })
    }

    function hitungmundur() {
        var countDownDate = new Date().getTime() + 3 * 15000; // Tambahkan 3 menit ke waktu saat ini

        var x = setInterval(function () {
            var now = new Date().getTime(); // Waktu sekarang

            var distance = countDownDate - now; // Hitung selisih waktu

            var minutes = Math.floor(distance / (1000 * 60)); // Hitung menit
            var seconds = Math.floor((distance % (1000 * 60)) / 1000); // Hitung detik

            // Menampilkan hitung mundur dalam elemen span
            document.getElementById("timeout").innerHTML = "Kirim ulang kode OTP dalam " + minutes + ":" + seconds;
            document.getElementById("timeout2").innerHTML = "Kirim ulang kode OTP dalam " + minutes + ":" + seconds;

            // Jika hitung mundur selesai, tampilkan pesan
            if (distance < 0) {
                clearInterval(x);
                document.getElementById("timeout").innerHTML = "<a id='kirimulang'> Kirim Ulang token </a>";
                document.getElementById("timeout2").innerHTML = "<a id='kirimulangOtp'> Kirim Ulang token </a>";

                // Tambahkan event listener untuk mengirim ulang token setelah waktu habis
                document.getElementById("kirimulang").addEventListener("click", function () {
                    // sendEmail();
                    kirimulangotp()
                    hitungmundur(); // Memulai hitung mundur lagi setelah mengirim ulang token
                });

                document.getElementById("kirimulangOtp").addEventListener("click", function () {
                    // sendEmail2();
                    kirimulangotp2()
                    hitungmundur(); // Memulai hitung mundur lagi setelah mengirim ulang token
                });
            }
        }, 1000);
    }


});