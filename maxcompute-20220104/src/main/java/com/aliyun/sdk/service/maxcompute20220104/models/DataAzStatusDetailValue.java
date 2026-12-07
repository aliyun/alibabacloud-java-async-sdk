// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link DataAzStatusDetailValue} extends {@link TeaModel}
 *
 * <p>DataAzStatusDetailValue</p>
 */
public class DataAzStatusDetailValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("storageAzStatus")
    private String storageAzStatus;

    @com.aliyun.core.annotation.NameInMap("computeAzStatus")
    private String computeAzStatus;

    private DataAzStatusDetailValue(Builder builder) {
        this.storageAzStatus = builder.storageAzStatus;
        this.computeAzStatus = builder.computeAzStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataAzStatusDetailValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return storageAzStatus
     */
    public String getStorageAzStatus() {
        return this.storageAzStatus;
    }

    /**
     * @return computeAzStatus
     */
    public String getComputeAzStatus() {
        return this.computeAzStatus;
    }

    public static final class Builder {
        private String storageAzStatus; 
        private String computeAzStatus; 

        private Builder() {
        } 

        private Builder(DataAzStatusDetailValue model) {
            this.storageAzStatus = model.storageAzStatus;
            this.computeAzStatus = model.computeAzStatus;
        } 

        /**
         * <p>The storage disaster recovery status of the zone. The valid values are the same as those of drStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        public Builder storageAzStatus(String storageAzStatus) {
            this.storageAzStatus = storageAzStatus;
            return this;
        }

        /**
         * <p>The compute disaster recovery status of the zone. If the status is enabled, inuse is returned. Otherwise, this field is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        public Builder computeAzStatus(String computeAzStatus) {
            this.computeAzStatus = computeAzStatus;
            return this;
        }

        public DataAzStatusDetailValue build() {
            return new DataAzStatusDetailValue(this);
        } 

    } 

}
