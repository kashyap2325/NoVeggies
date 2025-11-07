<?php
header('Content-Type: application/json');
    $data = array();
    $con = mysqli_connect('localhost','root','','fishious');
    if($con)
     {
        $q ="select * from items ";
        
        $dobo = mysqli_query($con,$q);
       
        if(mysqli_num_rows($dobo)!=0)
        {
            $i=0;
            while($res = mysqli_fetch_assoc($dobo))
            {
                $data[$i] = $res;
                $i++;
            }
            echo json_encode($data,JSON_PRETTY_PRINT);
        }
    }
?>