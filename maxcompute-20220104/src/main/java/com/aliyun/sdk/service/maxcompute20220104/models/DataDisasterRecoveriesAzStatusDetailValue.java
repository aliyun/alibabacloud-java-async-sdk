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
 * {@link DataDisasterRecoveriesAzStatusDetailValue} extends {@link TeaModel}
 *
 * <p>DataDisasterRecoveriesAzStatusDetailValue</p>
 */
public class DataDisasterRecoveriesAzStatusDetailValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("storageAzStatus")
    private String storageAzStatus;

    @com.aliyun.core.annotation.NameInMap("computeAzStatus")
    private String computeAzStatus;

    private DataDisasterRecoveriesAzStatusDetailValue(Builder builder) {
        this.storageAzStatus = builder.storageAzStatus;
        this.computeAzStatus = builder.computeAzStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataDisasterRecoveriesAzStatusDetailValue create() {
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

        private Builder(DataDisasterRecoveriesAzStatusDetailValue model) {
            this.storageAzStatus = model.storageAzStatus;
            this.computeAzStatus = model.computeAzStatus;
        } 

        /**
         * <p>The storage disaster recovery status. The valid values are the same as those of drStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        public Builder storageAzStatus(String storageAzStatus) {
            this.storageAzStatus = storageAzStatus;
            return this;
        }

        /**
         * <p>The compute disaster recovery status. The value is inuse for the source zone and reserved for the secondary zone. This parameter is empty if no matching compute disaster recovery configuration exists.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        public Builder computeAzStatus(String computeAzStatus) {
            this.computeAzStatus = computeAzStatus;
            return this;
        }

        public DataDisasterRecoveriesAzStatusDetailValue build() {
            return new DataDisasterRecoveriesAzStatusDetailValue(this);
        } 

    } 

}
