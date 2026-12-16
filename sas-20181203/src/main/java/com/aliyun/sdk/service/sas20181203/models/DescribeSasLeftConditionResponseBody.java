// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeSasLeftConditionResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSasLeftConditionResponseBody</p>
 */
public class DescribeSasLeftConditionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ConditionList")
    private java.util.List<ConditionList> conditionList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeSasLeftConditionResponseBody(Builder builder) {
        this.conditionList = builder.conditionList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasLeftConditionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conditionList
     */
    public java.util.List<ConditionList> getConditionList() {
        return this.conditionList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<ConditionList> conditionList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeSasLeftConditionResponseBody model) {
            this.conditionList = model.conditionList;
            this.requestId = model.requestId;
        } 

        /**
         * ConditionList.
         */
        public Builder conditionList(java.util.List<ConditionList> conditionList) {
            this.conditionList = conditionList;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeSasLeftConditionResponseBody build() {
            return new DescribeSasLeftConditionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSasLeftConditionResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSasLeftConditionResponseBody</p>
     */
    public static class ConditionList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ConditionList(Builder builder) {
            this.count = builder.count;
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConditionList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Integer count; 
            private String id; 
            private String name; 

            private Builder() {
            } 

            private Builder(ConditionList model) {
                this.count = model.count;
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * Count.
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * Id.
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ConditionList build() {
                return new ConditionList(this);
            } 

        } 

    }
}
