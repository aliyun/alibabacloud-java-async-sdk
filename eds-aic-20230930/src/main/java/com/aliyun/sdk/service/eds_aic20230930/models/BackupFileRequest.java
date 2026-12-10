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
 * {@link BackupFileRequest} extends {@link RequestModel}
 *
 * <p>BackupFileRequest</p>
 */
public class BackupFileRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AndroidInstanceIdList")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> androidInstanceIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupAll")
    private Boolean backupAll;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupFileName")
    private String backupFileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupFilePath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String backupFilePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupType")
    private String backupType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomScripts")
    private java.util.List<CustomScripts> customScripts;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExcludeAppList")
    private java.util.List<String> excludeAppList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExcludeSourceFilePathList")
    private java.util.List<String> excludeSourceFilePathList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceAppList")
    private java.util.List<String> sourceAppList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceFilePathList")
    private java.util.List<String> sourceFilePathList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadEndpoint")
    private String uploadEndpoint;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadType")
    private String uploadType;

    private BackupFileRequest(Builder builder) {
        super(builder);
        this.androidInstanceIdList = builder.androidInstanceIdList;
        this.backupAll = builder.backupAll;
        this.backupFileName = builder.backupFileName;
        this.backupFilePath = builder.backupFilePath;
        this.backupType = builder.backupType;
        this.customScripts = builder.customScripts;
        this.description = builder.description;
        this.excludeAppList = builder.excludeAppList;
        this.excludeSourceFilePathList = builder.excludeSourceFilePathList;
        this.sourceAppList = builder.sourceAppList;
        this.sourceFilePathList = builder.sourceFilePathList;
        this.uploadEndpoint = builder.uploadEndpoint;
        this.uploadType = builder.uploadType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BackupFileRequest create() {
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
     * @return backupFileName
     */
    public String getBackupFileName() {
        return this.backupFileName;
    }

    /**
     * @return backupFilePath
     */
    public String getBackupFilePath() {
        return this.backupFilePath;
    }

    /**
     * @return backupType
     */
    public String getBackupType() {
        return this.backupType;
    }

    /**
     * @return customScripts
     */
    public java.util.List<CustomScripts> getCustomScripts() {
        return this.customScripts;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return excludeAppList
     */
    public java.util.List<String> getExcludeAppList() {
        return this.excludeAppList;
    }

    /**
     * @return excludeSourceFilePathList
     */
    public java.util.List<String> getExcludeSourceFilePathList() {
        return this.excludeSourceFilePathList;
    }

    /**
     * @return sourceAppList
     */
    public java.util.List<String> getSourceAppList() {
        return this.sourceAppList;
    }

    /**
     * @return sourceFilePathList
     */
    public java.util.List<String> getSourceFilePathList() {
        return this.sourceFilePathList;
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

    public static final class Builder extends Request.Builder<BackupFileRequest, Builder> {
        private java.util.List<String> androidInstanceIdList; 
        private Boolean backupAll; 
        private String backupFileName; 
        private String backupFilePath; 
        private String backupType; 
        private java.util.List<CustomScripts> customScripts; 
        private String description; 
        private java.util.List<String> excludeAppList; 
        private java.util.List<String> excludeSourceFilePathList; 
        private java.util.List<String> sourceAppList; 
        private java.util.List<String> sourceFilePathList; 
        private String uploadEndpoint; 
        private String uploadType; 

        private Builder() {
            super();
        } 

        private Builder(BackupFileRequest request) {
            super(request);
            this.androidInstanceIdList = request.androidInstanceIdList;
            this.backupAll = request.backupAll;
            this.backupFileName = request.backupFileName;
            this.backupFilePath = request.backupFilePath;
            this.backupType = request.backupType;
            this.customScripts = request.customScripts;
            this.description = request.description;
            this.excludeAppList = request.excludeAppList;
            this.excludeSourceFilePathList = request.excludeSourceFilePathList;
            this.sourceAppList = request.sourceAppList;
            this.sourceFilePathList = request.sourceFilePathList;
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
         * <p>The name of the backup file.</p>
         * 
         * <strong>example:</strong>
         * <p>MyBackup</p>
         */
        public Builder backupFileName(String backupFileName) {
            this.putQueryParameter("BackupFileName", backupFileName);
            this.backupFileName = backupFileName;
            return this;
        }

        /**
         * <p>The upload address of the backup file.</p>
         * <blockquote>
         * <p>If you upload the file to an OSS bucket, call the describeBuckets operation to obtain the bucketName, and select ossObjectList to obtain the key. The key is the folder path in the OSS bucket. Concatenate them into <code>oss://${bucketName}/${key}</code>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         */
        public Builder backupFilePath(String backupFilePath) {
            this.putQueryParameter("BackupFilePath", backupFilePath);
            this.backupFilePath = backupFilePath;
            return this;
        }

        /**
         * <p>The full-device backup link mode (optional). Specifies the backup method used for full-device backup. Different methods have different instance version requirements. PARTIAL_FILE (default): if not specified, the system selects based on the existing policy. FULL_FILE: full-device backup, which requires image version &gt; 26.04 and Android system version 12, 14, or 17. FILE_SYSTEM: block-level file system image backup (fully retains file system data to resolve some app compatibility issues), which requires image version &gt;= 26.09 and Android system version 12 or 14. If the corresponding version requirements are not met, the default method is used. This parameter takes effect only for full-device backup of VM instances.</p>
         * 
         * <strong>example:</strong>
         * <p>PARTIAL_FILE</p>
         */
        public Builder backupType(String backupType) {
            this.putQueryParameter("BackupType", backupType);
            this.backupType = backupType;
            return this;
        }

        /**
         * <p>The user-defined backup scripts (optional). If this parameter is not specified, all instances use the built-in scripts of the platform, and the behavior remains exactly the same as before. Each item represents a script: if TestInstanceIds is specified, only the instances in the list use this script (which must be a subset of AndroidInstanceIdList); if not specified, the script serves as the full fallback script for this task (a task can have at most one item without TestInstanceIds). The array limit is 11. Contact Wuying technical support to use this field.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;OssBucket&quot;:&quot;my-bucket&quot;,&quot;OssObjectKey&quot;:&quot;script/backup.sh&quot;,&quot;OssEndpoint&quot;:&quot;oss-cn-hangzhou-internal.aliyuncs.com&quot;,&quot;OssRegion&quot;:&quot;cn-hangzhou&quot;}]</p>
         */
        public Builder customScripts(java.util.List<CustomScripts> customScripts) {
            this.putQueryParameter("CustomScripts", customScripts);
            this.customScripts = customScripts;
            return this;
        }

        /**
         * <p>The description of the backup file.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a request to back up /data</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The list of application package names excluded from full-device backup. For matched applications, only APK collection is skipped, and user data is backed up as usual. If this parameter is not specified, no applications are excluded.</p>
         */
        public Builder excludeAppList(java.util.List<String> excludeAppList) {
            this.putQueryParameter("ExcludeAppList", excludeAppList);
            this.excludeAppList = excludeAppList;
            return this;
        }

        /**
         * <p>The list of file paths in the Android container to exclude during backup.</p>
         */
        public Builder excludeSourceFilePathList(java.util.List<String> excludeSourceFilePathList) {
            this.putQueryParameter("ExcludeSourceFilePathList", excludeSourceFilePathList);
            this.excludeSourceFilePathList = excludeSourceFilePathList;
            return this;
        }

        /**
         * <p>The list of application package names to back up.</p>
         */
        public Builder sourceAppList(java.util.List<String> sourceAppList) {
            this.putQueryParameter("SourceAppList", sourceAppList);
            this.sourceAppList = sourceAppList;
            return this;
        }

        /**
         * <p>The list of file paths to back up.</p>
         */
        public Builder sourceFilePathList(java.util.List<String> sourceFilePathList) {
            this.putQueryParameter("SourceFilePathList", sourceFilePathList);
            this.sourceFilePathList = sourceFilePathList;
            return this;
        }

        /**
         * <p>The domain name of the backup address.</p>
         * <blockquote>
         * <p>If you upload the file to an OSS bucket, call the describeBuckets operation to obtain the bucket. If the cloud phone and the bucket are in the same region, obtain the intranetEndpoint field. If they are in different regions, obtain the extranetEndpoint field.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-shanghai-internal.aliyuncs.com</p>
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
        public BackupFileRequest build() {
            return new BackupFileRequest(this);
        } 

    } 

    /**
     * 
     * {@link BackupFileRequest} extends {@link TeaModel}
     *
     * <p>BackupFileRequest</p>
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
             * <p>The internal endpoint of the user OSS (must end with -internal.aliyuncs.com).</p>
             * 
             * <strong>example:</strong>
             * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
             */
            public Builder ossEndpoint(String ossEndpoint) {
                this.ossEndpoint = ossEndpoint;
                return this;
            }

            /**
             * <p>The objectKey of the user OSS (the path of the script in the bucket).</p>
             * 
             * <strong>example:</strong>
             * <p>script/backup.sh</p>
             */
            public Builder ossObjectKey(String ossObjectKey) {
                this.ossObjectKey = ossObjectKey;
                return this;
            }

            /**
             * <p>The region of the user OSS bucket (must be the same as the instance region).</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder ossRegion(String ossRegion) {
                this.ossRegion = ossRegion;
                return this;
            }

            /**
             * <p>Optional. The list of instance IDs bound to this script, which must be a subset of the current AndroidInstanceIdList. If this parameter is not specified, the script serves as the full fallback script for this task. Maximum 100.</p>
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
