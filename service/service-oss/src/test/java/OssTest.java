import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;

/**
 * @title OssTest
 * @Author: 常豪强
 * @create 2024/9/30 18:26
 **/
public class OssTest {
    public static void main(String[] args) {
        // Endpoint以华东1（杭州）为例，其它Region请按实际情况填写。
        String endpoint = "https://oss-cn-hangzhou.aliyuncs.com";
        // 阿里云账号AccessKey拥有所有API的访问权限，风险很高。强烈建议您创建并使用RAM用户进行API访问或日常运维，请登录RAM控制台创建RAM用户。
        String accessKeyId = "LTAI5tMXX67YQNwnx2CMYPr3";
        String accessKeySecret = "Nfp6kTD307lOrPHdjOHIhsHbi2oQ8M";
        // 填写Bucket名称，例如examplebucket。
        String bucketName = "yygh-chq2";

        // 创建OSSClient实例。
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);

        //创建存储空间。
        ossClient.createBucket(bucketName);

        //关闭0SSclient.

        ossClient.shutdown();

    }
}
