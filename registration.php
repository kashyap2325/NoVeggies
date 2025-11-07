<?php
    $con = mysqli_connect('localhost','root','','fishious');
    if ($con){
 $data1 = $_POST['data1'];
$data2 = $_POST['data2'];
$data3 = $_POST['data3'];
$data4 = $_POST['data4'];
$data5 = $_POST['data5'];
$data6 = $_POST['data6'];


       
        
        $q ="Insert into customer (c_name , c_addr , c_city , c_password , c_email , c_mob) values('" .$data1."','".$data2."','".$data3."','".$data6."','".$data4."','".$data5."') ";
        // ('John', 'Doe','xyz','231132','john@example.com','78945')
       if(mysqli_query($con,$q))
        {
            echo "Success";

        }
        else{
           echo "Error";
        }

   }
    else{
        echo "connetion failed";
    }