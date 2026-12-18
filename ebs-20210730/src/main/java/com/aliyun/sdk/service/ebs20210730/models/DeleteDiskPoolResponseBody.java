// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link DeleteDiskPoolResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteDiskPoolResponseBody</p>
 */
public class DeleteDiskPoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DiskCount")
    private Long diskCount;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DeleteDiskPoolResponseBody(Builder builder) {
        this.diskCount = builder.diskCount;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteDiskPoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diskCount
     */
    public Long getDiskCount() {
        return this.diskCount;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long diskCount; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DeleteDiskPoolResponseBody model) {
            this.diskCount = model.diskCount;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The number of cloud disks in the DiskPool. If the value is greater than 0, the DiskPool cannot be released.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder diskCount(Long diskCount) {
            this.diskCount = diskCount;
            return this;
        }

        /**
         * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>A1C00637-AC84-5EFD-89B5-D5CE39F0F2B1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeleteDiskPoolResponseBody build() {
            return new DeleteDiskPoolResponseBody(this);
        } 

    } 

}
