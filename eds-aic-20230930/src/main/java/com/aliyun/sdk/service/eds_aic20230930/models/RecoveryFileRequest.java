// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link RecoveryFileRequest} extends {@link RequestModel}
 *
 * <p>RecoveryFileRequest</p>
 */
public class RecoveryFileRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AndroidInstanceIdList")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> androidInstanceIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupAll")
    private Boolean backupAll;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupFileId")
    private String backupFileId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupFilePath")
    private String backupFilePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomScripts")
    private java.util.List<CustomScripts> customScripts;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExcludeAppList")
    private java.util.List<String> excludeAppList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadEndpoint")
    private String uploadEndpoint;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadType")
    private String uploadType;

    private RecoveryFileRequest(Builder builder) {
        super(builder);
        this.androidInstanceIdList = builder.androidInstanceIdList;
        this.backupAll = builder.backupAll;
        this.backupFileId = builder.backupFileId;
        this.backupFilePath = builder.backupFilePath;
        this.customScripts = builder.customScripts;
        this.excludeAppList = builder.excludeAppList;
        this.uploadEndpoint = builder.uploadEndpoint;
        this.uploadType = builder.uploadType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecoveryFileRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return androidInstanceIdList
     */
    public java.util.List<String> getAndroidInstanceIdList() {
        return this.androidInstanceIdList;
    }

    /**
     * @return backupAll
     */
    public Boolean getBackupAll() {
        return this.backupAll;
    }

    /**
     * @return backupFileId
     */
    public String getBackupFileId() {
        return this.backupFileId;
    }

    /**
     * @return backupFilePath
     */
    public String getBackupFilePath() {
        return this.backupFilePath;
    }

    /**
     * @return customScripts
     */
    public java.util.List<CustomScripts> getCustomScripts() {
        return this.customScripts;
    }

    /**
     * @return excludeAppList
     */
    public java.util.List<String> getExcludeAppList() {
        return this.excludeAppList;
    }

    /**
     * @return uploadEndpoint
     */
    public String getUploadEndpoint() {
        return this.uploadEndpoint;
    }

    /**
     * @return uploadType
     */
    public String getUploadType() {
        return this.uploadType;
    }

    public static final class Builder extends Request.Builder<RecoveryFileRequest, Builder> {
        private java.util.List<String> androidInstanceIdList; 
        private Boolean backupAll; 
        private String backupFileId; 
        private String backupFilePath; 
        private java.util.List<CustomScripts> customScripts; 
        private java.util.List<String> excludeAppList; 
        private String uploadEndpoint; 
        private String uploadType; 

        private Builder() {
            super();
        } 

        private Builder(RecoveryFileRequest request) {
            super(request);
            this.androidInstanceIdList = request.androidInstanceIdList;
            this.backupAll = request.backupAll;
            this.backupFileId = request.backupFileId;
            this.backupFilePath = request.backupFilePath;
            this.customScripts = request.customScripts;
            this.excludeAppList = request.excludeAppList;
            this.uploadEndpoint = request.uploadEndpoint;
            this.uploadType = request.uploadType;
        } 

        /**
         * <p>The list of instance IDs.</p>
         * <p>This parameter is required.</p>
         */
        public Builder androidInstanceIdList(java.util.List<String> androidInstanceIdList) {
            this.putQueryParameter("AndroidInstanceIdList", androidInstanceIdList);
            this.androidInstanceIdList = androidInstanceIdList;
            return this;
        }

        /**
         * <p>Specifies whether to perform a full-device backup.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder backupAll(Boolean backupAll) {
            this.putQueryParameter("BackupAll", backupAll);
            this.backupAll = backupAll;
            return this;
        }

        /**
         * <p>The ID of the backup file.</p>
         * 
         * <strong>example:</strong>
         * <p>bf-azhps4rdyi2th****</p>
         */
        public Builder backupFileId(String backupFileId) {
            this.putQueryParameter("BackupFileId", backupFileId);
            this.backupFileId = backupFileId;
            return this;
        }

        /**
         * <p>The OSS address where the backup file is uploaded.
         * <notice>Call the DescribeBuckets operation to obtain the bucket name, and select ossObjectList to obtain the key. The key is the path of the backup file. Concatenate them into the format &quot;oss://${bucketName}/${key}&quot;.</notice></p>
         */
        public Builder backupFilePath(String backupFilePath) {
            this.putQueryParameter("BackupFilePath", backupFilePath);
            this.backupFilePath = backupFilePath;
            return this;
        }

        /**
         * <p>The custom restoration scripts. This parameter is optional. If this parameter is not specified, all instances use the built-in scripts of the platform, and the behavior remains exactly the same as before. Each item represents a script. If TestInstanceIds is specified, only the instances in the list use the script, which must be a subset of AndroidInstanceIdList. If TestInstanceIds is not specified, the script serves as the fallback script for all instances in the current task. A task can have at most one item without TestInstanceIds. The maximum array size is 11.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;OssBucket&quot;:&quot;my-bucket&quot;,&quot;OssObjectKey&quot;:&quot;script/recover.sh&quot;,&quot;OssEndpoint&quot;:&quot;oss-cn-hangzhou-internal.aliyuncs.com&quot;,&quot;OssRegion&quot;:&quot;cn-hangzhou&quot;}]</p>
         */
        public Builder customScripts(java.util.List<CustomScripts> customScripts) {
            this.putQueryParameter("CustomScripts", customScripts);
            this.customScripts = customScripts;
            return this;
        }

        /**
         * <p>The list of excluded app package names for full-device restoration. Matched apps are not uninstalled and their APKs are not installed (compatible with legacy backups containing APKs), and only user data is replaced. Empty shells must be installed by the customer by running the pm install command. If this parameter is not specified, no apps are excluded.</p>
         */
        public Builder excludeAppList(java.util.List<String> excludeAppList) {
            this.putQueryParameter("ExcludeAppList", excludeAppList);
            this.excludeAppList = excludeAppList;
            return this;
        }

        /**
         * <p>The domain name of the backup address.
         * <notice>Call the DescribeBuckets operation to obtain the bucket. If the cloud phone and the bucket are in the same region, obtain the IntranetEndpoint field. If they are in different regions, obtain the ExtranetEndpoint field.</notice></p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
         */
        public Builder uploadEndpoint(String uploadEndpoint) {
            this.putQueryParameter("UploadEndpoint", uploadEndpoint);
            this.uploadEndpoint = uploadEndpoint;
            return this;
        }

        /**
         * <p>The backup type.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        public Builder uploadType(String uploadType) {
            this.putQueryParameter("UploadType", uploadType);
            this.uploadType = uploadType;
            return this;
        }

        @Override
        public RecoveryFileRequest build() {
            return new RecoveryFileRequest(this);
        } 

    } 

    /**
     * 
     * {@link RecoveryFileRequest} extends {@link TeaModel}
     *
     * <p>RecoveryFileRequest</p>
     */
    public static class CustomScripts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OssBucket")
        private String ossBucket;

        @com.aliyun.core.annotation.NameInMap("OssEndpoint")
        private String ossEndpoint;

        @com.aliyun.core.annotation.NameInMap("OssObjectKey")
        private String ossObjectKey;

        @com.aliyun.core.annotation.NameInMap("OssRegion")
        private String ossRegion;

        @com.aliyun.core.annotation.NameInMap("TestInstanceIds")
        private java.util.List<String> testInstanceIds;

        private CustomScripts(Builder builder) {
            this.ossBucket = builder.ossBucket;
            this.ossEndpoint = builder.ossEndpoint;
            this.ossObjectKey = builder.ossObjectKey;
            this.ossRegion = builder.ossRegion;
            this.testInstanceIds = builder.testInstanceIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomScripts create() {
            return builder().build();
        }

        /**
         * @return ossBucket
         */
        public String getOssBucket() {
            return this.ossBucket;
        }

        /**
         * @return ossEndpoint
         */
        public String getOssEndpoint() {
            return this.ossEndpoint;
        }

        /**
         * @return ossObjectKey
         */
        public String getOssObjectKey() {
            return this.ossObjectKey;
        }

        /**
         * @return ossRegion
         */
        public String getOssRegion() {
            return this.ossRegion;
        }

        /**
         * @return testInstanceIds
         */
        public java.util.List<String> getTestInstanceIds() {
            return this.testInstanceIds;
        }

        public static final class Builder {
            private String ossBucket; 
            private String ossEndpoint; 
            private String ossObjectKey; 
            private String ossRegion; 
            private java.util.List<String> testInstanceIds; 

            private Builder() {
            } 

            private Builder(CustomScripts model) {
                this.ossBucket = model.ossBucket;
                this.ossEndpoint = model.ossEndpoint;
                this.ossObjectKey = model.ossObjectKey;
                this.ossRegion = model.ossRegion;
                this.testInstanceIds = model.testInstanceIds;
            } 

            /**
             * <p>The name of the user OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>my-bucket</p>
             */
            public Builder ossBucket(String ossBucket) {
                this.ossBucket = ossBucket;
                return this;
            }

            /**
             * <p>The internal endpoint of the user OSS. The endpoint must end with -internal.aliyuncs.com.</p>
             * 
             * <strong>example:</strong>
             * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
             */
            public Builder ossEndpoint(String ossEndpoint) {
                this.ossEndpoint = ossEndpoint;
                return this;
            }

            /**
             * <p>The object key of the user OSS, which is the path of the script in the bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>script/recover.sh</p>
             */
            public Builder ossObjectKey(String ossObjectKey) {
                this.ossObjectKey = ossObjectKey;
                return this;
            }

            /**
             * <p>The region of the user OSS bucket. The region must be the same as the region of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder ossRegion(String ossRegion) {
                this.ossRegion = ossRegion;
                return this;
            }

            /**
             * <p>The list of instance IDs bound to the script. This parameter is optional. The IDs must be a subset of AndroidInstanceIdList. If this parameter is not specified, the script serves as the fallback script for all instances in the current task. You can specify up to 100 instance IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;acp-0n4k52uiyon472rq0&quot;]</p>
             */
            public Builder testInstanceIds(java.util.List<String> testInstanceIds) {
                this.testInstanceIds = testInstanceIds;
                return this;
            }

            public CustomScripts build() {
                return new CustomScripts(this);
            } 

        } 

    }
}
