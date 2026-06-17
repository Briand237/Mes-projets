import { Routes } from '@angular/router';
import { Home } from './home/home';
import { Home2 } from './home2/home2';
import { Evenement } from './evenement/evenement';
import { Athlete } from './athlete/athlete';
import { Inscription } from './inscription/inscription';
import { Sport } from './sport/sport';
import { Plus } from './plus/plus';
import { Apropos} from './apropos/apropos';

export const routes: Routes = [
    {path:'',component:Home },
    {path:'home2' ,component:Home2 ,title:'Home2'},
    {path:'evenement' ,component:Evenement ,title:'Evenement'},
    {path:'athlete' ,component:Athlete ,title:'Athlete'},
    {path:'inscription' ,component:Inscription ,title:'Inscription'},
    {path:'sport' ,component:Sport ,title:'Sport'},
    {path:'plus' ,component:Plus ,title:'Plus'},
    {path:'apropos' ,component:Apropos ,title:'Apropos'}

];

