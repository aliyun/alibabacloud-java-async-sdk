// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link TaskDifficultyRouting} extends {@link TeaModel}
 *
 * <p>TaskDifficultyRouting</p>
 */
public class TaskDifficultyRouting extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("tierShares")
    private TierShares tierShares;

    private TaskDifficultyRouting(Builder builder) {
        this.tierShares = builder.tierShares;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TaskDifficultyRouting create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return tierShares
     */
    public TierShares getTierShares() {
        return this.tierShares;
    }

    public static final class Builder {
        private TierShares tierShares; 

        private Builder() {
        } 

        private Builder(TaskDifficultyRouting model) {
            this.tierShares = model.tierShares;
        } 

        /**
         * <p>The target percentages for the economy, standard, and premium tiers. When specified, all three values must be provided and sum to 100. If omitted, the percentage is equally distributed among the three tiers.</p>
         */
        public Builder tierShares(TierShares tierShares) {
            this.tierShares = tierShares;
            return this;
        }

        public TaskDifficultyRouting build() {
            return new TaskDifficultyRouting(this);
        } 

    } 

    /**
     * 
     * {@link TaskDifficultyRouting} extends {@link TeaModel}
     *
     * <p>TaskDifficultyRouting</p>
     */
    public static class TierShares extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("economy")
        private Integer economy;

        @com.aliyun.core.annotation.NameInMap("premium")
        private Integer premium;

        @com.aliyun.core.annotation.NameInMap("standard")
        private Integer standard;

        private TierShares(Builder builder) {
            this.economy = builder.economy;
            this.premium = builder.premium;
            this.standard = builder.standard;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TierShares create() {
            return builder().build();
        }

        /**
         * @return economy
         */
        public Integer getEconomy() {
            return this.economy;
        }

        /**
         * @return premium
         */
        public Integer getPremium() {
            return this.premium;
        }

        /**
         * @return standard
         */
        public Integer getStandard() {
            return this.standard;
        }

        public static final class Builder {
            private Integer economy; 
            private Integer premium; 
            private Integer standard; 

            private Builder() {
            } 

            private Builder(TierShares model) {
                this.economy = model.economy;
                this.premium = model.premium;
                this.standard = model.standard;
            } 

            /**
             * <p>The target percentage for the economy tier. Valid values: integers from 0 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder economy(Integer economy) {
                this.economy = economy;
                return this;
            }

            /**
             * <p>The target percentage for the premium tier. Valid values: integers from 0 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder premium(Integer premium) {
                this.premium = premium;
                return this;
            }

            /**
             * <p>The target percentage for the standard tier. Valid values: integers from 0 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder standard(Integer standard) {
                this.standard = standard;
                return this;
            }

            public TierShares build() {
                return new TierShares(this);
            } 

        } 

    }
}
