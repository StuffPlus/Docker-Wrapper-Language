package org.xtext.example.dockerwrapper.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.xtext.example.dockerwrapper.services.DwrapGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalDwrapParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'Service'", "'type:'", "'version:'", "'exposing'", "'port:'", "'depends'", "'on'", "'.'", "'maps'", "'to'", "'host'", "'port'", "'env'", "'='", "'mounts'", "'replicas'"
    };
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int RULE_INT=6;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalDwrapParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalDwrapParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalDwrapParser.tokenNames; }
    public String getGrammarFileName() { return "InternalDwrap.g"; }



     	private DwrapGrammarAccess grammarAccess;

        public InternalDwrapParser(TokenStream input, DwrapGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Architecture";
       	}

       	@Override
       	protected DwrapGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleArchitecture"
    // InternalDwrap.g:64:1: entryRuleArchitecture returns [EObject current=null] : iv_ruleArchitecture= ruleArchitecture EOF ;
    public final EObject entryRuleArchitecture() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleArchitecture = null;


        try {
            // InternalDwrap.g:64:53: (iv_ruleArchitecture= ruleArchitecture EOF )
            // InternalDwrap.g:65:2: iv_ruleArchitecture= ruleArchitecture EOF
            {
             newCompositeNode(grammarAccess.getArchitectureRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleArchitecture=ruleArchitecture();

            state._fsp--;

             current =iv_ruleArchitecture; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleArchitecture"


    // $ANTLR start "ruleArchitecture"
    // InternalDwrap.g:71:1: ruleArchitecture returns [EObject current=null] : ( (lv_statements_0_0= ruleStatement ) )* ;
    public final EObject ruleArchitecture() throws RecognitionException {
        EObject current = null;

        EObject lv_statements_0_0 = null;



        	enterRule();

        try {
            // InternalDwrap.g:77:2: ( ( (lv_statements_0_0= ruleStatement ) )* )
            // InternalDwrap.g:78:2: ( (lv_statements_0_0= ruleStatement ) )*
            {
            // InternalDwrap.g:78:2: ( (lv_statements_0_0= ruleStatement ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==RULE_ID||LA1_0==11) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDwrap.g:79:3: (lv_statements_0_0= ruleStatement )
            	    {
            	    // InternalDwrap.g:79:3: (lv_statements_0_0= ruleStatement )
            	    // InternalDwrap.g:80:4: lv_statements_0_0= ruleStatement
            	    {

            	    				newCompositeNode(grammarAccess.getArchitectureAccess().getStatementsStatementParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_3);
            	    lv_statements_0_0=ruleStatement();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getArchitectureRule());
            	    				}
            	    				add(
            	    					current,
            	    					"statements",
            	    					lv_statements_0_0,
            	    					"org.xtext.example.dockerwrapper.Dwrap.Statement");
            	    				afterParserOrEnumRuleCall();
            	    			

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleArchitecture"


    // $ANTLR start "entryRuleStatement"
    // InternalDwrap.g:100:1: entryRuleStatement returns [EObject current=null] : iv_ruleStatement= ruleStatement EOF ;
    public final EObject entryRuleStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatement = null;


        try {
            // InternalDwrap.g:100:50: (iv_ruleStatement= ruleStatement EOF )
            // InternalDwrap.g:101:2: iv_ruleStatement= ruleStatement EOF
            {
             newCompositeNode(grammarAccess.getStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStatement=ruleStatement();

            state._fsp--;

             current =iv_ruleStatement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalDwrap.g:107:1: ruleStatement returns [EObject current=null] : (this_Service_0= ruleService | this_Dependency_1= ruleDependency | this_Mapping_2= ruleMapping | this_EnvironmentVariable_3= ruleEnvironmentVariable | this_Volume_4= ruleVolume | this_ReplicaConfig_5= ruleReplicaConfig ) ;
    public final EObject ruleStatement() throws RecognitionException {
        EObject current = null;

        EObject this_Service_0 = null;

        EObject this_Dependency_1 = null;

        EObject this_Mapping_2 = null;

        EObject this_EnvironmentVariable_3 = null;

        EObject this_Volume_4 = null;

        EObject this_ReplicaConfig_5 = null;



        	enterRule();

        try {
            // InternalDwrap.g:113:2: ( (this_Service_0= ruleService | this_Dependency_1= ruleDependency | this_Mapping_2= ruleMapping | this_EnvironmentVariable_3= ruleEnvironmentVariable | this_Volume_4= ruleVolume | this_ReplicaConfig_5= ruleReplicaConfig ) )
            // InternalDwrap.g:114:2: (this_Service_0= ruleService | this_Dependency_1= ruleDependency | this_Mapping_2= ruleMapping | this_EnvironmentVariable_3= ruleEnvironmentVariable | this_Volume_4= ruleVolume | this_ReplicaConfig_5= ruleReplicaConfig )
            {
            // InternalDwrap.g:114:2: (this_Service_0= ruleService | this_Dependency_1= ruleDependency | this_Mapping_2= ruleMapping | this_EnvironmentVariable_3= ruleEnvironmentVariable | this_Volume_4= ruleVolume | this_ReplicaConfig_5= ruleReplicaConfig )
            int alt2=6;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==11) ) {
                alt2=1;
            }
            else if ( (LA2_0==RULE_ID) ) {
                switch ( input.LA(2) ) {
                case 19:
                    {
                    alt2=3;
                    }
                    break;
                case 16:
                    {
                    alt2=2;
                    }
                    break;
                case 23:
                    {
                    alt2=4;
                    }
                    break;
                case 25:
                    {
                    alt2=5;
                    }
                    break;
                case 26:
                    {
                    alt2=6;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 2, 2, input);

                    throw nvae;
                }

            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalDwrap.g:115:3: this_Service_0= ruleService
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getServiceParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Service_0=ruleService();

                    state._fsp--;


                    			current = this_Service_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDwrap.g:124:3: this_Dependency_1= ruleDependency
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getDependencyParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Dependency_1=ruleDependency();

                    state._fsp--;


                    			current = this_Dependency_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalDwrap.g:133:3: this_Mapping_2= ruleMapping
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getMappingParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Mapping_2=ruleMapping();

                    state._fsp--;


                    			current = this_Mapping_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalDwrap.g:142:3: this_EnvironmentVariable_3= ruleEnvironmentVariable
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getEnvironmentVariableParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_EnvironmentVariable_3=ruleEnvironmentVariable();

                    state._fsp--;


                    			current = this_EnvironmentVariable_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalDwrap.g:151:3: this_Volume_4= ruleVolume
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getVolumeParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_Volume_4=ruleVolume();

                    state._fsp--;


                    			current = this_Volume_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalDwrap.g:160:3: this_ReplicaConfig_5= ruleReplicaConfig
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getReplicaConfigParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_ReplicaConfig_5=ruleReplicaConfig();

                    state._fsp--;


                    			current = this_ReplicaConfig_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleService"
    // InternalDwrap.g:172:1: entryRuleService returns [EObject current=null] : iv_ruleService= ruleService EOF ;
    public final EObject entryRuleService() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleService = null;


        try {
            // InternalDwrap.g:172:48: (iv_ruleService= ruleService EOF )
            // InternalDwrap.g:173:2: iv_ruleService= ruleService EOF
            {
             newCompositeNode(grammarAccess.getServiceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleService=ruleService();

            state._fsp--;

             current =iv_ruleService; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleService"


    // $ANTLR start "ruleService"
    // InternalDwrap.g:179:1: ruleService returns [EObject current=null] : (otherlv_0= 'Service' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'type:' ( (lv_type_3_0= RULE_ID ) ) (otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) ) )? otherlv_6= 'exposing' otherlv_7= 'port:' ( (lv_port_8_0= RULE_INT ) ) ) ;
    public final EObject ruleService() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_type_3_0=null;
        Token otherlv_4=null;
        Token lv_version_5_0=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token lv_port_8_0=null;


        	enterRule();

        try {
            // InternalDwrap.g:185:2: ( (otherlv_0= 'Service' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'type:' ( (lv_type_3_0= RULE_ID ) ) (otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) ) )? otherlv_6= 'exposing' otherlv_7= 'port:' ( (lv_port_8_0= RULE_INT ) ) ) )
            // InternalDwrap.g:186:2: (otherlv_0= 'Service' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'type:' ( (lv_type_3_0= RULE_ID ) ) (otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) ) )? otherlv_6= 'exposing' otherlv_7= 'port:' ( (lv_port_8_0= RULE_INT ) ) )
            {
            // InternalDwrap.g:186:2: (otherlv_0= 'Service' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'type:' ( (lv_type_3_0= RULE_ID ) ) (otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) ) )? otherlv_6= 'exposing' otherlv_7= 'port:' ( (lv_port_8_0= RULE_INT ) ) )
            // InternalDwrap.g:187:3: otherlv_0= 'Service' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'type:' ( (lv_type_3_0= RULE_ID ) ) (otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) ) )? otherlv_6= 'exposing' otherlv_7= 'port:' ( (lv_port_8_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getServiceAccess().getServiceKeyword_0());
            		
            // InternalDwrap.g:191:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDwrap.g:192:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDwrap.g:192:4: (lv_name_1_0= RULE_ID )
            // InternalDwrap.g:193:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getServiceAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getServiceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getServiceAccess().getTypeKeyword_2());
            		
            // InternalDwrap.g:213:3: ( (lv_type_3_0= RULE_ID ) )
            // InternalDwrap.g:214:4: (lv_type_3_0= RULE_ID )
            {
            // InternalDwrap.g:214:4: (lv_type_3_0= RULE_ID )
            // InternalDwrap.g:215:5: lv_type_3_0= RULE_ID
            {
            lv_type_3_0=(Token)match(input,RULE_ID,FOLLOW_6); 

            					newLeafNode(lv_type_3_0, grammarAccess.getServiceAccess().getTypeIDTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getServiceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"type",
            						lv_type_3_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalDwrap.g:231:3: (otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==13) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalDwrap.g:232:4: otherlv_4= 'version:' ( (lv_version_5_0= RULE_STRING ) )
                    {
                    otherlv_4=(Token)match(input,13,FOLLOW_7); 

                    				newLeafNode(otherlv_4, grammarAccess.getServiceAccess().getVersionKeyword_4_0());
                    			
                    // InternalDwrap.g:236:4: ( (lv_version_5_0= RULE_STRING ) )
                    // InternalDwrap.g:237:5: (lv_version_5_0= RULE_STRING )
                    {
                    // InternalDwrap.g:237:5: (lv_version_5_0= RULE_STRING )
                    // InternalDwrap.g:238:6: lv_version_5_0= RULE_STRING
                    {
                    lv_version_5_0=(Token)match(input,RULE_STRING,FOLLOW_8); 

                    						newLeafNode(lv_version_5_0, grammarAccess.getServiceAccess().getVersionSTRINGTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getServiceRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"version",
                    							lv_version_5_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_6=(Token)match(input,14,FOLLOW_9); 

            			newLeafNode(otherlv_6, grammarAccess.getServiceAccess().getExposingKeyword_5());
            		
            otherlv_7=(Token)match(input,15,FOLLOW_10); 

            			newLeafNode(otherlv_7, grammarAccess.getServiceAccess().getPortKeyword_6());
            		
            // InternalDwrap.g:263:3: ( (lv_port_8_0= RULE_INT ) )
            // InternalDwrap.g:264:4: (lv_port_8_0= RULE_INT )
            {
            // InternalDwrap.g:264:4: (lv_port_8_0= RULE_INT )
            // InternalDwrap.g:265:5: lv_port_8_0= RULE_INT
            {
            lv_port_8_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_port_8_0, grammarAccess.getServiceAccess().getPortINTTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getServiceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"port",
            						lv_port_8_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleService"


    // $ANTLR start "entryRuleDependency"
    // InternalDwrap.g:285:1: entryRuleDependency returns [EObject current=null] : iv_ruleDependency= ruleDependency EOF ;
    public final EObject entryRuleDependency() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDependency = null;


        try {
            // InternalDwrap.g:285:51: (iv_ruleDependency= ruleDependency EOF )
            // InternalDwrap.g:286:2: iv_ruleDependency= ruleDependency EOF
            {
             newCompositeNode(grammarAccess.getDependencyRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDependency=ruleDependency();

            state._fsp--;

             current =iv_ruleDependency; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDependency"


    // $ANTLR start "ruleDependency"
    // InternalDwrap.g:292:1: ruleDependency returns [EObject current=null] : ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'depends' otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '.' ) ;
    public final EObject ruleDependency() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalDwrap.g:298:2: ( ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'depends' otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '.' ) )
            // InternalDwrap.g:299:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'depends' otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '.' )
            {
            // InternalDwrap.g:299:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'depends' otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '.' )
            // InternalDwrap.g:300:3: ( (otherlv_0= RULE_ID ) ) otherlv_1= 'depends' otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '.'
            {
            // InternalDwrap.g:300:3: ( (otherlv_0= RULE_ID ) )
            // InternalDwrap.g:301:4: (otherlv_0= RULE_ID )
            {
            // InternalDwrap.g:301:4: (otherlv_0= RULE_ID )
            // InternalDwrap.g:302:5: otherlv_0= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDependencyRule());
            					}
            				
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_11); 

            					newLeafNode(otherlv_0, grammarAccess.getDependencyAccess().getSourceServiceCrossReference_0_0());
            				

            }


            }

            otherlv_1=(Token)match(input,16,FOLLOW_12); 

            			newLeafNode(otherlv_1, grammarAccess.getDependencyAccess().getDependsKeyword_1());
            		
            otherlv_2=(Token)match(input,17,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getDependencyAccess().getOnKeyword_2());
            		
            // InternalDwrap.g:321:3: ( (otherlv_3= RULE_ID ) )
            // InternalDwrap.g:322:4: (otherlv_3= RULE_ID )
            {
            // InternalDwrap.g:322:4: (otherlv_3= RULE_ID )
            // InternalDwrap.g:323:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDependencyRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_13); 

            					newLeafNode(otherlv_3, grammarAccess.getDependencyAccess().getTargetServiceCrossReference_3_0());
            				

            }


            }

            otherlv_4=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getDependencyAccess().getFullStopKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDependency"


    // $ANTLR start "entryRuleMapping"
    // InternalDwrap.g:342:1: entryRuleMapping returns [EObject current=null] : iv_ruleMapping= ruleMapping EOF ;
    public final EObject entryRuleMapping() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMapping = null;


        try {
            // InternalDwrap.g:342:48: (iv_ruleMapping= ruleMapping EOF )
            // InternalDwrap.g:343:2: iv_ruleMapping= ruleMapping EOF
            {
             newCompositeNode(grammarAccess.getMappingRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMapping=ruleMapping();

            state._fsp--;

             current =iv_ruleMapping; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMapping"


    // $ANTLR start "ruleMapping"
    // InternalDwrap.g:349:1: ruleMapping returns [EObject current=null] : ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'maps' otherlv_2= 'to' otherlv_3= 'host' otherlv_4= 'port' ( (lv_hostPort_5_0= RULE_INT ) ) ) ;
    public final EObject ruleMapping() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_hostPort_5_0=null;


        	enterRule();

        try {
            // InternalDwrap.g:355:2: ( ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'maps' otherlv_2= 'to' otherlv_3= 'host' otherlv_4= 'port' ( (lv_hostPort_5_0= RULE_INT ) ) ) )
            // InternalDwrap.g:356:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'maps' otherlv_2= 'to' otherlv_3= 'host' otherlv_4= 'port' ( (lv_hostPort_5_0= RULE_INT ) ) )
            {
            // InternalDwrap.g:356:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'maps' otherlv_2= 'to' otherlv_3= 'host' otherlv_4= 'port' ( (lv_hostPort_5_0= RULE_INT ) ) )
            // InternalDwrap.g:357:3: ( (otherlv_0= RULE_ID ) ) otherlv_1= 'maps' otherlv_2= 'to' otherlv_3= 'host' otherlv_4= 'port' ( (lv_hostPort_5_0= RULE_INT ) )
            {
            // InternalDwrap.g:357:3: ( (otherlv_0= RULE_ID ) )
            // InternalDwrap.g:358:4: (otherlv_0= RULE_ID )
            {
            // InternalDwrap.g:358:4: (otherlv_0= RULE_ID )
            // InternalDwrap.g:359:5: otherlv_0= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMappingRule());
            					}
            				
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_14); 

            					newLeafNode(otherlv_0, grammarAccess.getMappingAccess().getServiceServiceCrossReference_0_0());
            				

            }


            }

            otherlv_1=(Token)match(input,19,FOLLOW_15); 

            			newLeafNode(otherlv_1, grammarAccess.getMappingAccess().getMapsKeyword_1());
            		
            otherlv_2=(Token)match(input,20,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getMappingAccess().getToKeyword_2());
            		
            otherlv_3=(Token)match(input,21,FOLLOW_17); 

            			newLeafNode(otherlv_3, grammarAccess.getMappingAccess().getHostKeyword_3());
            		
            otherlv_4=(Token)match(input,22,FOLLOW_10); 

            			newLeafNode(otherlv_4, grammarAccess.getMappingAccess().getPortKeyword_4());
            		
            // InternalDwrap.g:386:3: ( (lv_hostPort_5_0= RULE_INT ) )
            // InternalDwrap.g:387:4: (lv_hostPort_5_0= RULE_INT )
            {
            // InternalDwrap.g:387:4: (lv_hostPort_5_0= RULE_INT )
            // InternalDwrap.g:388:5: lv_hostPort_5_0= RULE_INT
            {
            lv_hostPort_5_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_hostPort_5_0, grammarAccess.getMappingAccess().getHostPortINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMappingRule());
            					}
            					setWithLastConsumed(
            						current,
            						"hostPort",
            						lv_hostPort_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMapping"


    // $ANTLR start "entryRuleEnvironmentVariable"
    // InternalDwrap.g:408:1: entryRuleEnvironmentVariable returns [EObject current=null] : iv_ruleEnvironmentVariable= ruleEnvironmentVariable EOF ;
    public final EObject entryRuleEnvironmentVariable() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEnvironmentVariable = null;


        try {
            // InternalDwrap.g:408:60: (iv_ruleEnvironmentVariable= ruleEnvironmentVariable EOF )
            // InternalDwrap.g:409:2: iv_ruleEnvironmentVariable= ruleEnvironmentVariable EOF
            {
             newCompositeNode(grammarAccess.getEnvironmentVariableRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEnvironmentVariable=ruleEnvironmentVariable();

            state._fsp--;

             current =iv_ruleEnvironmentVariable; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnvironmentVariable"


    // $ANTLR start "ruleEnvironmentVariable"
    // InternalDwrap.g:415:1: ruleEnvironmentVariable returns [EObject current=null] : ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'env' ( (lv_key_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_value_4_0= RULE_STRING ) ) ) ;
    public final EObject ruleEnvironmentVariable() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_key_2_0=null;
        Token otherlv_3=null;
        Token lv_value_4_0=null;


        	enterRule();

        try {
            // InternalDwrap.g:421:2: ( ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'env' ( (lv_key_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_value_4_0= RULE_STRING ) ) ) )
            // InternalDwrap.g:422:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'env' ( (lv_key_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_value_4_0= RULE_STRING ) ) )
            {
            // InternalDwrap.g:422:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'env' ( (lv_key_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_value_4_0= RULE_STRING ) ) )
            // InternalDwrap.g:423:3: ( (otherlv_0= RULE_ID ) ) otherlv_1= 'env' ( (lv_key_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_value_4_0= RULE_STRING ) )
            {
            // InternalDwrap.g:423:3: ( (otherlv_0= RULE_ID ) )
            // InternalDwrap.g:424:4: (otherlv_0= RULE_ID )
            {
            // InternalDwrap.g:424:4: (otherlv_0= RULE_ID )
            // InternalDwrap.g:425:5: otherlv_0= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEnvironmentVariableRule());
            					}
            				
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_18); 

            					newLeafNode(otherlv_0, grammarAccess.getEnvironmentVariableAccess().getServiceServiceCrossReference_0_0());
            				

            }


            }

            otherlv_1=(Token)match(input,23,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getEnvironmentVariableAccess().getEnvKeyword_1());
            		
            // InternalDwrap.g:440:3: ( (lv_key_2_0= RULE_ID ) )
            // InternalDwrap.g:441:4: (lv_key_2_0= RULE_ID )
            {
            // InternalDwrap.g:441:4: (lv_key_2_0= RULE_ID )
            // InternalDwrap.g:442:5: lv_key_2_0= RULE_ID
            {
            lv_key_2_0=(Token)match(input,RULE_ID,FOLLOW_19); 

            					newLeafNode(lv_key_2_0, grammarAccess.getEnvironmentVariableAccess().getKeyIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEnvironmentVariableRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,24,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getEnvironmentVariableAccess().getEqualsSignKeyword_3());
            		
            // InternalDwrap.g:462:3: ( (lv_value_4_0= RULE_STRING ) )
            // InternalDwrap.g:463:4: (lv_value_4_0= RULE_STRING )
            {
            // InternalDwrap.g:463:4: (lv_value_4_0= RULE_STRING )
            // InternalDwrap.g:464:5: lv_value_4_0= RULE_STRING
            {
            lv_value_4_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_value_4_0, grammarAccess.getEnvironmentVariableAccess().getValueSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEnvironmentVariableRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnvironmentVariable"


    // $ANTLR start "entryRuleVolume"
    // InternalDwrap.g:484:1: entryRuleVolume returns [EObject current=null] : iv_ruleVolume= ruleVolume EOF ;
    public final EObject entryRuleVolume() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVolume = null;


        try {
            // InternalDwrap.g:484:47: (iv_ruleVolume= ruleVolume EOF )
            // InternalDwrap.g:485:2: iv_ruleVolume= ruleVolume EOF
            {
             newCompositeNode(grammarAccess.getVolumeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleVolume=ruleVolume();

            state._fsp--;

             current =iv_ruleVolume; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleVolume"


    // $ANTLR start "ruleVolume"
    // InternalDwrap.g:491:1: ruleVolume returns [EObject current=null] : ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'mounts' ( (lv_hostPath_2_0= RULE_STRING ) ) otherlv_3= 'to' ( (lv_containerPath_4_0= RULE_STRING ) ) ) ;
    public final EObject ruleVolume() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_hostPath_2_0=null;
        Token otherlv_3=null;
        Token lv_containerPath_4_0=null;


        	enterRule();

        try {
            // InternalDwrap.g:497:2: ( ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'mounts' ( (lv_hostPath_2_0= RULE_STRING ) ) otherlv_3= 'to' ( (lv_containerPath_4_0= RULE_STRING ) ) ) )
            // InternalDwrap.g:498:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'mounts' ( (lv_hostPath_2_0= RULE_STRING ) ) otherlv_3= 'to' ( (lv_containerPath_4_0= RULE_STRING ) ) )
            {
            // InternalDwrap.g:498:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'mounts' ( (lv_hostPath_2_0= RULE_STRING ) ) otherlv_3= 'to' ( (lv_containerPath_4_0= RULE_STRING ) ) )
            // InternalDwrap.g:499:3: ( (otherlv_0= RULE_ID ) ) otherlv_1= 'mounts' ( (lv_hostPath_2_0= RULE_STRING ) ) otherlv_3= 'to' ( (lv_containerPath_4_0= RULE_STRING ) )
            {
            // InternalDwrap.g:499:3: ( (otherlv_0= RULE_ID ) )
            // InternalDwrap.g:500:4: (otherlv_0= RULE_ID )
            {
            // InternalDwrap.g:500:4: (otherlv_0= RULE_ID )
            // InternalDwrap.g:501:5: otherlv_0= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getVolumeRule());
            					}
            				
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_20); 

            					newLeafNode(otherlv_0, grammarAccess.getVolumeAccess().getServiceServiceCrossReference_0_0());
            				

            }


            }

            otherlv_1=(Token)match(input,25,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getVolumeAccess().getMountsKeyword_1());
            		
            // InternalDwrap.g:516:3: ( (lv_hostPath_2_0= RULE_STRING ) )
            // InternalDwrap.g:517:4: (lv_hostPath_2_0= RULE_STRING )
            {
            // InternalDwrap.g:517:4: (lv_hostPath_2_0= RULE_STRING )
            // InternalDwrap.g:518:5: lv_hostPath_2_0= RULE_STRING
            {
            lv_hostPath_2_0=(Token)match(input,RULE_STRING,FOLLOW_15); 

            					newLeafNode(lv_hostPath_2_0, grammarAccess.getVolumeAccess().getHostPathSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getVolumeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"hostPath",
            						lv_hostPath_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,20,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getVolumeAccess().getToKeyword_3());
            		
            // InternalDwrap.g:538:3: ( (lv_containerPath_4_0= RULE_STRING ) )
            // InternalDwrap.g:539:4: (lv_containerPath_4_0= RULE_STRING )
            {
            // InternalDwrap.g:539:4: (lv_containerPath_4_0= RULE_STRING )
            // InternalDwrap.g:540:5: lv_containerPath_4_0= RULE_STRING
            {
            lv_containerPath_4_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_containerPath_4_0, grammarAccess.getVolumeAccess().getContainerPathSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getVolumeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"containerPath",
            						lv_containerPath_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleVolume"


    // $ANTLR start "entryRuleReplicaConfig"
    // InternalDwrap.g:560:1: entryRuleReplicaConfig returns [EObject current=null] : iv_ruleReplicaConfig= ruleReplicaConfig EOF ;
    public final EObject entryRuleReplicaConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleReplicaConfig = null;


        try {
            // InternalDwrap.g:560:54: (iv_ruleReplicaConfig= ruleReplicaConfig EOF )
            // InternalDwrap.g:561:2: iv_ruleReplicaConfig= ruleReplicaConfig EOF
            {
             newCompositeNode(grammarAccess.getReplicaConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleReplicaConfig=ruleReplicaConfig();

            state._fsp--;

             current =iv_ruleReplicaConfig; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleReplicaConfig"


    // $ANTLR start "ruleReplicaConfig"
    // InternalDwrap.g:567:1: ruleReplicaConfig returns [EObject current=null] : ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'replicas' ( (lv_count_2_0= RULE_INT ) ) ) ;
    public final EObject ruleReplicaConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_count_2_0=null;


        	enterRule();

        try {
            // InternalDwrap.g:573:2: ( ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'replicas' ( (lv_count_2_0= RULE_INT ) ) ) )
            // InternalDwrap.g:574:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'replicas' ( (lv_count_2_0= RULE_INT ) ) )
            {
            // InternalDwrap.g:574:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= 'replicas' ( (lv_count_2_0= RULE_INT ) ) )
            // InternalDwrap.g:575:3: ( (otherlv_0= RULE_ID ) ) otherlv_1= 'replicas' ( (lv_count_2_0= RULE_INT ) )
            {
            // InternalDwrap.g:575:3: ( (otherlv_0= RULE_ID ) )
            // InternalDwrap.g:576:4: (otherlv_0= RULE_ID )
            {
            // InternalDwrap.g:576:4: (otherlv_0= RULE_ID )
            // InternalDwrap.g:577:5: otherlv_0= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getReplicaConfigRule());
            					}
            				
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_21); 

            					newLeafNode(otherlv_0, grammarAccess.getReplicaConfigAccess().getServiceServiceCrossReference_0_0());
            				

            }


            }

            otherlv_1=(Token)match(input,26,FOLLOW_10); 

            			newLeafNode(otherlv_1, grammarAccess.getReplicaConfigAccess().getReplicasKeyword_1());
            		
            // InternalDwrap.g:592:3: ( (lv_count_2_0= RULE_INT ) )
            // InternalDwrap.g:593:4: (lv_count_2_0= RULE_INT )
            {
            // InternalDwrap.g:593:4: (lv_count_2_0= RULE_INT )
            // InternalDwrap.g:594:5: lv_count_2_0= RULE_INT
            {
            lv_count_2_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_count_2_0, grammarAccess.getReplicaConfigAccess().getCountINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getReplicaConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"count",
            						lv_count_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleReplicaConfig"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000812L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000006000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000004000000L});

}