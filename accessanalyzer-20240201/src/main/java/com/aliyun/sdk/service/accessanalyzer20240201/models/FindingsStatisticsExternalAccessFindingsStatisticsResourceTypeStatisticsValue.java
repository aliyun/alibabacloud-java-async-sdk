// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue} extends {@link TeaModel}
 *
 * <p>FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue</p>
 */
public class FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("TotalActiveCrossAccount")
    private Long totalActiveCrossAccount;

    @com.aliyun.core.annotation.NameInMap("TotalActivePublic")
    private Long totalActivePublic;

    private FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue(Builder builder) {
        this.totalActiveCrossAccount = builder.totalActiveCrossAccount;
        this.totalActivePublic = builder.totalActivePublic;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return totalActiveCrossAccount
     */
    public Long getTotalActiveCrossAccount() {
        return this.totalActiveCrossAccount;
    }

    /**
     * @return totalActivePublic
     */
    public Long getTotalActivePublic() {
        return this.totalActivePublic;
    }

    public static final class Builder {
        private Long totalActiveCrossAccount; 
        private Long totalActivePublic; 

        private Builder() {
        } 

        private Builder(FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue model) {
            this.totalActiveCrossAccount = model.totalActiveCrossAccount;
            this.totalActivePublic = model.totalActivePublic;
        } 

        /**
         * <p>The number of active findings with external access for the resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalActiveCrossAccount(Long totalActiveCrossAccount) {
            this.totalActiveCrossAccount = totalActiveCrossAccount;
            return this;
        }

        /**
         * <p>The number of active findings with public access for the resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder totalActivePublic(Long totalActivePublic) {
            this.totalActivePublic = totalActivePublic;
            return this;
        }

        public FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue build() {
            return new FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue(this);
        } 

    } 

}
