<?php
    $con = mysqli_connect('localhost','root','','fishious');
    if ($con){
        $user = $_POST['data1'];
        $pwd = $_POST['data2'];
        
        $q ="SELECT * FROM customer WHERE c_name ='".$user."' and c_password ='".$pwd."'";
        $rs =mysqli_query($con,$q);
        $data=",";
       if(mysqli_num_rows($rs)>0)
        {
            if($row=mysqli_fetch_assoc($rs))
            {
                $id = $row['c_id'];
                $name = $row['c_name'];
                $addr = $row['c_addr'];
                $city = $row['c_city'];
                $email = $row['c_email'] ;
                $mobile = $row['c_mob'];
                $data = $data.$id." , ".$name." , ".$addr." , ".$city." , ".$email." , ".$mobile;

            }
            echo "Success".$data;
         
        }
        else
        {
           echo "Error";
        }

   }
    
    else
    {
        echo "connetion failed";
    }
    ?>