// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link DescribeBoundRamUsersResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeBoundRamUsersResponseBody</p>
 */
public class DescribeBoundRamUsersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RamIds")
    private java.util.List<String> ramIds;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeBoundRamUsersResponseBody(Builder builder) {
        this.ramIds = builder.ramIds;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeBoundRamUsersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ramIds
     */
    public java.util.List<String> getRamIds() {
        return this.ramIds;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<String> ramIds; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeBoundRamUsersResponseBody model) {
            this.ramIds = model.ramIds;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of bound RAM user IDs.</p>
         */
        public Builder ramIds(java.util.List<String> ramIds) {
            this.ramIds = ramIds;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeBoundRamUsersResponseBody build() {
            return new DescribeBoundRamUsersResponseBody(this);
        } 

    } 

}
