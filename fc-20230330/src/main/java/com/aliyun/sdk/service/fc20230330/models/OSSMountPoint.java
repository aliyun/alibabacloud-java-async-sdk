// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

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
 * {@link OSSMountPoint} extends {@link TeaModel}
 *
 * <p>OSSMountPoint</p>
 */
public class OSSMountPoint extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("bucketName")
    @com.aliyun.core.annotation.Validation(maxLength = 64, minLength = 3)
    private String bucketName;

    @com.aliyun.core.annotation.NameInMap("bucketPath")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String bucketPath;

    @com.aliyun.core.annotation.NameInMap("endpoint")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String endpoint;

    @com.aliyun.core.annotation.NameInMap("mountDir")
    @com.aliyun.core.annotation.Validation(maxLength = 64, minLength = 2)
    private String mountDir;

    @com.aliyun.core.annotation.NameInMap("nonempty")
    private Boolean nonempty;

    @com.aliyun.core.annotation.NameInMap("readOnly")
    private Boolean readOnly;

    private OSSMountPoint(Builder builder) {
        this.bucketName = builder.bucketName;
        this.bucketPath = builder.bucketPath;
        this.endpoint = builder.endpoint;
        this.mountDir = builder.mountDir;
        this.nonempty = builder.nonempty;
        this.readOnly = builder.readOnly;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OSSMountPoint create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bucketName
     */
    public String getBucketName() {
        return this.bucketName;
    }

    /**
     * @return bucketPath
     */
    public String getBucketPath() {
        return this.bucketPath;
    }

    /**
     * @return endpoint
     */
    public String getEndpoint() {
        return this.endpoint;
    }

    /**
     * @return mountDir
     */
    public String getMountDir() {
        return this.mountDir;
    }

    /**
     * @return nonempty
     */
    public Boolean getNonempty() {
        return this.nonempty;
    }

    /**
     * @return readOnly
     */
    public Boolean getReadOnly() {
        return this.readOnly;
    }

    public static final class Builder {
        private String bucketName; 
        private String bucketPath; 
        private String endpoint; 
        private String mountDir; 
        private Boolean nonempty; 
        private Boolean readOnly; 

        private Builder() {
        } 

        private Builder(OSSMountPoint model) {
            this.bucketName = model.bucketName;
            this.bucketPath = model.bucketPath;
            this.endpoint = model.endpoint;
            this.mountDir = model.mountDir;
            this.nonempty = model.nonempty;
            this.readOnly = model.readOnly;
        } 

        /**
         * <p>The mounted OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>my-bucket</p>
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * <p>The mounted OSS bucket path.</p>
         * 
         * <strong>example:</strong>
         * <p>/my-dir</p>
         */
        public Builder bucketPath(String bucketPath) {
            this.bucketPath = bucketPath;
            return this;
        }

        /**
         * <p>The OSS endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://oss-cn-shanghai.aliyuncs.com">http://oss-cn-shanghai.aliyuncs.com</a></p>
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * <p>The mount directory.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/dir</p>
         */
        public Builder mountDir(String mountDir) {
            this.mountDir = mountDir;
            return this;
        }

        /**
         * <p>Specifies whether to allow mounting OSS to a local directory that contains existing files or subdirectories.</p>
         */
        public Builder nonempty(Boolean nonempty) {
            this.nonempty = nonempty;
            return this;
        }

        /**
         * <p>Specifies whether the mount is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        public OSSMountPoint build() {
            return new OSSMountPoint(this);
        } 

    } 

}
