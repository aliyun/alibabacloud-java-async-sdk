// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nas20170626.models;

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
 * {@link UpgradeFileSystemRequest} extends {@link RequestModel}
 *
 * <p>UpgradeFileSystemRequest</p>
 */
public class UpgradeFileSystemRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Capacity")
    private Long capacity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileSystemId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileSystemId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadCacheCapacity")
    private Long readCacheCapacity;

    private UpgradeFileSystemRequest(Builder builder) {
        super(builder);
        this.capacity = builder.capacity;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.fileSystemId = builder.fileSystemId;
        this.readCacheCapacity = builder.readCacheCapacity;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpgradeFileSystemRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return capacity
     */
    public Long getCapacity() {
        return this.capacity;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return fileSystemId
     */
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    /**
     * @return readCacheCapacity
     */
    public Long getReadCacheCapacity() {
        return this.readCacheCapacity;
    }

    public static final class Builder extends Request.Builder<UpgradeFileSystemRequest, Builder> {
        private Long capacity; 
        private String clientToken; 
        private Boolean dryRun; 
        private String fileSystemId; 
        private Long readCacheCapacity; 

        private Builder() {
            super();
        } 

        private Builder(UpgradeFileSystemRequest request) {
            super(request);
            this.capacity = request.capacity;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.fileSystemId = request.fileSystemId;
            this.readCacheCapacity = request.readCacheCapacity;
        } 

        /**
         * <p>The capacity of the file system after the expansion.</p>
         * <p>The new capacity must be greater than the original capacity of the file system. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder capacity(Long capacity) {
            this.putQueryParameter("Capacity", capacity);
            this.capacity = capacity;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, and you must make sure that the value is unique among different requests.</p>
         * <p>The client token can contain only ASCII characters and cannot exceed 64 characters in length. For more information, see <a href="https://help.aliyun.com/document_detail/25693.html">How to ensure idempotence</a>.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request may be different.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-42665544****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run on the request.</p>
         * <p>A dry run checks whether the parameters are valid and whether resources are available. The system does not actually perform the operation or generate fees.</p>
         * <p>Valid values:  </p>
         * <ul>
         * <li>true: performs a dry run. The system checks the required parameters, request format, service limits, and NAS resource availability. If the request fails the dry run, an error message is returned. If the request passes the dry run, the HTTP status code 200 is returned and the FileSystemId parameter is empty.  </li>
         * <li>false (default): sends a normal request and directly creates the instance after the request passes the check.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The ID of the file system.</p>
         * <ul>
         * <li>Extreme NAS: The ID must start with <code>extreme-</code>, such as extreme-0015****.</li>
         * <li>CPFS: The ID must start with <code>cpfs-</code>, such as cpfs-125487****.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>extreme-0015****</p>
         */
        public Builder fileSystemId(String fileSystemId) {
            this.putQueryParameter("FileSystemId", fileSystemId);
            this.fileSystemId = fileSystemId;
            return this;
        }

        /**
         * <p>The read cache capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>11264</p>
         */
        public Builder readCacheCapacity(Long readCacheCapacity) {
            this.putQueryParameter("ReadCacheCapacity", readCacheCapacity);
            this.readCacheCapacity = readCacheCapacity;
            return this;
        }

        @Override
        public UpgradeFileSystemRequest build() {
            return new UpgradeFileSystemRequest(this);
        } 

    } 

}
